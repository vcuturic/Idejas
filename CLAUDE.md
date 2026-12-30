# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

Idejas is a community platform for publishing ideas, finding collaborators, forming teams, and selling, auctioning or transferring ideas. `Backend/` (Kotlin, Spring Boot 4, JDK 25) and `Frontend/` (React 19, TypeScript, Vite) are independent projects with no root-level build. `Database/` holds schema documentation and practice SQL only; the live schema is the Flyway migrations.

## Commands

Backend (from `Backend/`; use `gradlew.bat` on Windows):

```
./gradlew bootRun
./gradlew build
./gradlew compileKotlin        # quick check, needs no database
./gradlew test
./gradlew test --tests "rs.idejas.BackendApplicationTests.contextLoads"
```

Frontend (from `Frontend/`; there is no test runner):

```
npm run dev
npm run build                  # tsc -b && vite build
npm run lint
npx tsc -b                     # type-check only
```

## Environment

- The backend needs `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` as real environment variables. Nothing in Spring or Gradle loads `Backend/.env`; it is read by the IntelliJ EnvFile plugin, so export the variables when running from a terminal.
- The only backend test is a `@SpringBootTest` that connects to the PostgreSQL database in those variables and runs Flyway against it. There is no H2 or Testcontainers setup.
- The frontend reads `VITE_BACKEND_URL` and `VITE_PRIMEUI_LICENSE` (see `Frontend/.env.example`).
- The backend runs on port 8081. `CorsConfig` allows only `http://localhost:5173`, Vite's default port.

## Backend architecture

Layers under `rs.idejas`: `api` (controllers, DTOs) → `bl` (services, mappers) → `dal` (entities, Spring Data repositories). Services return DTOs, never entities; hand-written `@Component` mappers convert between them. `open-in-view` is false, so lazy relations must be loaded inside a transaction in the service layer.

Most of the domain exists only as entities and migrations. Only users (list) and posts (list, create) are exposed through the API. There is no authentication: `PostController` creates every post as hardcoded user id 1, so that user must exist.

### Schema and entities

- Flyway (`src/main/resources/db/migration`) owns the schema, and Hibernate runs with `ddl-auto: validate`. An entity change needs a matching migration or startup fails.
- `Idea` shares its primary key with `Post` (`@MapsId`): an idea is an extension of a post, so its post must exist first.
- `Comment` is separate from `Post` and nests through `parent_id`.
- Status and role values are plain strings in the entities, constrained by SQL `CHECK` clauses in the migrations.
- Entities were originally generated with hibernate-tools and have since been edited by hand. The plugin configuration is commented out in `build.gradle.kts`.
- Annotations on entity properties use the `@field:` target.

### Known migration problems

- Two migrations are both numbered V14 (`create_comments_table` and `create_idea_ownership_history_table`). Flyway rejects duplicate versions.
- `V11__create_post_votes_table.sql` is missing a comma after the `post_liked` column, so it fails on an empty database.

## Post content format

Post content is a TipTap document. The frontend sends `JSON.stringify(editor.getJSON())` as a string, the backend carries it as a `String` in DTOs and stores it as `jsonb`, and `PostCard` calls `JSON.parse` and renders it in a read-only editor. The editor and the renderer must use the same TipTap extensions.

## Frontend architecture

`components` call `services` (plain `fetch` wrappers, no HTTP or state library), which return the types in `models`. These types are maintained by hand and have drifted from the backend: `Post.author` is a `User`, while `PostDTO` returns only `authorId`, and `getPost(id)` calls an endpoint that does not exist.

`UserList.tsx` imports `services/UserService`, but the file is `userService.ts`. This resolves on Windows and breaks on case-sensitive file systems.

## Rules
- Controllers call bl only, never repositories directly.
- Controllers return DTOs, never entities.
- Never hand-edit the generated entities in dal. Tell me what schema change is needed.