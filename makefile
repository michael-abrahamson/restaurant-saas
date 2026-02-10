make backend:
	mvn spring-boot:run 

make frontend:
	cd frontend && npm run dev

make dev:
	make backend &
	make frontend