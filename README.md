# Mall Finder

MD 101 Final Laboratory Examination — III-BSIT B

An Android app (Java) for finding malls: browse them, see details and open them in Maps, and add, edit and delete entries stored in Cloudflare D1.

## Members and roles

| Member | Role |
|---|---|
| Sarmiento, Arquel | Backend: Cloudflare D1 and Worker API |
| Abiang, Anthony | Navigation, theme and icon |
| Bugasto, Irvine | Read: list, Detail screen, Categories |
| Cruz, Kent Daryl | Create, Update, Delete |
| Zacarias, Marcus | Data, README, testing |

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
