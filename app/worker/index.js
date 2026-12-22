const json = (data, status = 200) => Response.json(data, { status });

// Reads and checks the request body for POST and PUT
async function readSpot(request) {
  let body;
  try {
    body = await request.json();
  } catch {
    return { error: "Body must be valid JSON" };
  }
  if (!body || typeof body !== "object") return { error: "Body must be a JSON object" };

  for (const field of ["name", "town", "category"]) {
    if (typeof body[field] !== "string" || !body[field].trim()) {
      return { error: `${field} is required` };
    }
  }
  const price = Number(body.price ?? 0);
  if (!Number.isFinite(price) || price < 0) return { error: "price must be 0 or higher" };

  return {
    values: [
      body.name.trim(),
      body.town.trim(),
      body.category.trim(),
      String(body.description ?? "").trim(),
      price,
      String(body.image_url ?? "").trim(),
    ],
  };
}

const findSpot = (env, id) =>
  env.DB.prepare("SELECT * FROM spots WHERE id = ?").bind(id).first();

export default {
  async fetch(request, env) {
    const path = new URL(request.url).pathname.replace(/\/+$/, "");
    const match = path.match(/^\/spots(?:\/([^/]+))?$/);
    if (!match) return json({ error: "Route not found" }, 404);

    const method = request.method;
    const hasId = match[1] !== undefined;
    const id = Number(match[1]);
    if (hasId && (!Number.isInteger(id) || id < 1)) return json({ error: "Invalid id" }, 400);

    try {
      if (!hasId && method === "GET") {
        const { results } = await env.DB.prepare("SELECT * FROM spots ORDER BY id DESC").all();
        return json(results);
      }

      if (!hasId && method === "POST") {
        const { error, values } = await readSpot(request);
        if (error) return json({ error }, 400);
        const result = await env.DB.prepare(
          "INSERT INTO spots (name, town, category, description, price, image_url) VALUES (?, ?, ?, ?, ?, ?)"
        ).bind(...values).run();
        return json(await findSpot(env, result.meta.last_row_id), 201);
      }

      if (hasId && ["GET", "PUT", "DELETE"].includes(method)) {
        const spot = await findSpot(env, id);
        if (!spot) return json({ error: "Spot not found" }, 404);

        if (method === "GET") return json(spot);

        if (method === "PUT") {
          const { error, values } = await readSpot(request);
          if (error) return json({ error }, 400);
          await env.DB.prepare(
            "UPDATE spots SET name = ?, town = ?, category = ?, description = ?, price = ?, image_url = ? WHERE id = ?"
          ).bind(...values, id).run();
          return json(await findSpot(env, id));
        }

        await env.DB.prepare("DELETE FROM spots WHERE id = ?").bind(id).run();
        return json({ message: "Spot deleted", id });
      }

      return json({ error: "Route not found" }, 404);
    } catch (e) {
      console.error(e);
      return json({ error: "Server error" }, 500);
    }
  },
};
