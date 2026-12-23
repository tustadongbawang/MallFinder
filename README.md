# Mall Finder

MD 101 Final Laboratory Examination — III-BSIT B

An Android app (Java) for finding malls: browse them, see details and open them in Maps, and add, edit and delete entries stored in Cloudflare D1.

## Members and roles

| Member | Role |
|---|---|
| Sarmiento, Arquel | Leader: plans the work, keeps the repo, sends the submission email |
| Abiang, Anthony | Backend: D1 table, schema.sql and the Worker API; deploys |
| Bugasto, Irvine | Navigation: MainActivity, fragments, bottom bar and app drawer |
| Cruz, Kent Daryl | Data screens: RecyclerView, Detail activity and the Volley CRUD calls |
| Zacarias, Marcus | Design and docs: layouts, icon and colors, README and the demo video |

## Live Worker API

https://foodtrip-api.foodtrip-api.workers.dev/spots

Endpoints: `GET /spots`, `GET /spots/:id`, `POST /spots`, `PUT /spots/:id`, `DELETE /spots/:id` (all return JSON; invalid input gives 400, unknown routes or ids give 404).

## Libraries

- **Volley**: HTTP requests for all CRUD calls to the Worker
- **RecyclerView**: scrolling list of malls
- **CardView**: card layout for each list item
- **Glide**: loads mall images from URLs

## Project structure

- `app/`: Android Studio project
- `worker/`: `index.js`, `wrangler.jsonc`, `schema.sql`
- `screenshots/`: app screenshots

## Screenshots

![Explore](screenshots/01-explore.jpg)
![Detail](screenshots/02-detail.jpg)
![Add](screenshots/03-add.jpg)
![Categories](screenshots/04-categories.jpg)
