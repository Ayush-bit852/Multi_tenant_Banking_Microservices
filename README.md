Banking Enterprise - Complete (Clean Enterprise Code)

Quick start (requires Docker + Maven):

1. unzip the project and `cd banking-enterprise-complete`
2. Build & run everything:
   docker compose up --build

3. Wait until Postgres is healthy.

4. Create tenant schemas:
   docker exec -it pg_banking psql -U postgres -d banking -c "CREATE SCHEMA tenant1;"
   docker exec -it pg_banking psql -U postgres -d banking -c "CREATE SCHEMA tenant2;"

5. Access endpoints via gateway with header X-Tenant-ID:
   curl -H "X-Tenant-ID: tenant1" http://localhost:8080/customers

Eureka: http://localhost:8761
Gateway: http://localhost:8080
Dashboard: http://localhost:8090/dashboard/summary
