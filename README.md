# scala-litter-box
# =============================================================================
# Java and JVM
# =============================================================================

*.class
*.tasty
*.log
*.hprof
*.jfr

# JVM crash and diagnostic files
hs_err_pid*
replay_pid*
java_pid*
core
core.*

# =============================================================================
# Scala and sbt
# =============================================================================

target/
project/target/
project/project/
project/boot/
project/plugins/project/

.cache/
.history
.lib/
.sbt/
.ivy2/
.coursier/
.scala-build/
.scala_dependencies
.worksheet/

# =============================================================================
# Scala development tooling
# =============================================================================

.bsp/
.bloop/
.metals/
.ammonite/
.scalafmt-cache/
.semanticdb/

# =============================================================================
# IntelliJ IDEA
# =============================================================================

.idea/
*.iml
*.ipr
*.iws
out/

# =============================================================================
# Visual Studio Code
# =============================================================================

.vscode/
.history/

# =============================================================================
# Eclipse
# =============================================================================

.classpath
.project
.settings/
.cache-main
.cache-tests

# =============================================================================
# Testing and code coverage
# =============================================================================

coverage/
coverage-report/
test-results/
test-reports/
test-output/
reports/
.scoverage/
scoverage-data/
scoverage-report/
jacoco.exec

# =============================================================================
# Docker and local infrastructure
# =============================================================================

docker-compose.override.yml
docker-compose.override.yaml
compose.override.yml
compose.override.yaml

.docker/
.docker-data/
docker-data/
volumes/

# =============================================================================
# Apache Kafka
# =============================================================================

kafka-data/
kafka-logs/
kafka-storage/
zookeeper-data/
zookeeper-logs/

# =============================================================================
# Environment variables and sensitive configuration
# =============================================================================

.env
.env.*
!.env.example
!.env.template
!.env.sample

secrets/
credentials/
credentials.json

*.pem
*.key
*.p12
*.pfx
*.jks
*.keystore
*.truststore

application-local.conf
application-local.json
application-local.yml
application-local.yaml
application-local.properties

# =============================================================================
# Logs and temporary files
# =============================================================================

logs/
tmp/
temp/

*.tmp
*.temp
*.bak
*.swp
*.swo
*.orig
*~

# =============================================================================
# Build artefacts and distributions
# =============================================================================

dist/
build/
*.jar
*.war
*.ear

# =============================================================================
# macOS
# =============================================================================

.DS_Store
.AppleDouble
.LSOverride
.Spotlight-V100
.Trashes
.fseventsd
._*

# =============================================================================
# Windows
# =============================================================================

Thumbs.db
Desktop.ini
$RECYCLE.BIN/

# =============================================================================
# Linux
# =============================================================================

.directory
.Trash-*
.nfs*