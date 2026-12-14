# DevSecOps Pipeline Demo

A small Java 21 / Spring Boot application that demonstrates a pull-request-to-production delivery pipeline with automated security gates. Deployments are simulations; no application server is provisioned.

## Application

- `GET /api/hello` returns a JSON greeting.
- `GET /actuator/health` exposes the Spring Boot health check.
- JUnit unit tests run with Surefire; HTTP integration tests run with Failsafe.
- `./mvnw verify` enforces at least 80% line coverage with JaCoCo. The Spring Boot launcher class is excluded as generated entry-point boilerplate.
- Pull requests get a JaCoCo coverage comment from [madrapps/jacoco-report](https://github.com/Madrapps/jacoco-report), updated on each run. The action reports *instruction* coverage, while the merge-blocking gate is Maven's 80% *line* coverage check in `Build and test`, so the percentages can differ and the comment's ✅/❌ can disagree with the gate. The comment is informational: its job is not a required check and never fails on coverage, only on errors such as a missing report. Fork and Dependabot PRs have read-only tokens, so their report appears in the workflow run summary instead of a comment.

Run locally with `./mvnw spring-boot:run`, then visit `http://localhost:8080/api/hello`.

## Pipeline

```mermaid
flowchart LR
    PR[Pull request to main] --> V[Build, unit + integration tests, 80% coverage]
    PR --> D[Dependency Review]
    PR --> T[Trivy filesystem + container]
    PR --> G[Gitleaks]
    PR --> Q[CodeQL]
    V -->|all required checks pass| M[Merge to main]
    M --> R[Repeat verification and security scans]
    R --> I[Build, scan, and push immutable GHCR image]
    I --> S[Staging deployment simulation]
    S -->|required human approval| P[Production deployment simulation]
```

Pull requests run build and test, JaCoCo, GitHub Dependency Review, Trivy filesystem and image scans, Gitleaks, and CodeQL. High and critical findings block merges. Merges to `main` repeat the verification gates, scan and publish an image to GHCR, simulate staging, then wait for approval in the protected `production` environment before simulating promotion of the same image digest.

The `staging` and `production` environments are restricted to `main`. Production requires approval from `chrced`. Repository rules require a pull request and the verification/security checks, and disallow force pushes.

The Trivy ignore file documents two Spring Framework view-related CVEs that are not reachable in this JSON-only app: it defines no XSLT views or Server-Sent Events endpoints. Other high and critical findings remain blocking.

## Demonstrations

1. Open a normal change PR and confirm the required checks pass. After merge, the release workflow publishes the image and reaches the production approval gate.
2. Open the separate critical-dependency demonstration PR to see dependency review and vulnerability scans block it. Do not merge that PR.

The workflow does not approve production on its own. Review the pending deployment in GitHub and approve it manually to continue the simulation.
