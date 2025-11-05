CURRENT_DATE := $(shell date +"%Y%m%d%H%M%S")
APP_IMAGE = ghcr.io/nkwadoma/nkwadoma-be
# dev-run: 
# 	docker-compose -f docker-compose-dev.yml up 

# dev-build-run:
# 	docker-compose -f docker-compose-dev.yml up --force-recreate --build

build:
	docker build -t $(APP_IMAGE):$(CURRENT_DATE) .

push:
	docker push $(APP_IMAGE):$(CURRENT_DATE)

publish:
	act -b --rm \
	-W .github/workflows/ci.yml \
	-j test \
	--artifact-server-path /tmp/artifacts \
	| tee ci.log

publish:
	act -b --rm \
	-W .github/workflows/ci.yml \
	-j publish \
	--artifact-server-path /tmp/artifacts \
	| tee ci.log

# build-no-cache:
# 	docker build --no-cache -t ghcr.io/nkwadoma/nkwadoma-fe:$(CURRENT_DATE) .