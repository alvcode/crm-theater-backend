.PHONY: dev stop migration

MIGRATION_DIR := src/main/resources/db/migration

dev:
	@test -f .env || cp .env.example .env
	docker compose up -d --wait

stop:
	docker compose down

mc:
	@test -n "$(name)" || { echo "Usage: make migration name=<snake_case_description>"; exit 1; }
	@mkdir -p "$(MIGRATION_DIR)"; \
	last=$$(ls "$(MIGRATION_DIR)"/V*__*.sql 2>/dev/null | sed -E 's/.*\/V([0-9]+)__.*/\1/' | sort -n | tail -n1); \
	next=$$(( $${last:-0} + 1 )); \
	file="$(MIGRATION_DIR)/V$${next}__$(name).sql"; \
	if [ -e "$$file" ]; then echo "Already exists: $$file"; exit 1; fi; \
	printf -- '-- %s\n' "$$(date -u +%Y-%m-%dT%H:%M:%SZ)" > "$$file"; \
	echo "Created $$file"
