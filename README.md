<<<<<<< HEAD
# Shazam API QA Automation - Serenity BDD Framework

**Framework Prueba Tecnica QA automation Rappipay**.

## ** Dependencias ** 
| Libreria  | Version  | Proposito  |
|-----------|----------|------------|
| serenity-core	| 4.1.5 |	Core BDD framework |
| serenity-cucumber |	4.1.5 |	Cucumber integration |
| serenity-rest-assured |	4.1.5 |	REST API |
| rest-assured |	5.4.0 | 	HTTP + JSONPath |
| hamcrest |	2.2 |	Assertions |
## **Requerimientos Cumplidos**

| Requerimiento | Evidencia |
|---------------|-----------|
| Maven dependencias | `pom.xml` |
| Java 11+ | `<maven.compiler.release>11` |
| Serenity BDD + Cucumber | `serenity-cucumber:4.1.5` |
| Serenity REST Assured | API interactions |
| Arquitectura capas | Screenplay Pattern |
| 1 scenario/endpoint | `shazam_api.feature` |
| Validaciones exhaustivas | Status + JSON + headers |

## **Arquitectura - Decisiones de Diseño**

## **Screenplay Pattern**

Runner (Ejecución) → Steps (Negocio) → Tasks (API)
├── ShazamRunner.java     → @CucumberWithSerenity
│   ↓
├── ShazamSteps.java      → Given/When/Then
│   ↓
└── ShazamTasks.java      → RestAssured.given()

## **Por qué?**
Screen play me permite con mayor facilidad separar el lenguaje de negocio de la implementacion tecnica
Los tags de cucumber permiten filtros de integracion continua ejecutable
Surefire me permite paralelizacion y generar Reportes JSON
## **Instrucciones Ejecución**

### **1. instrucciones ejecucion clonar y ejecutar (con las especificaciones tecnicas previamente instaladas)**
```bash
git clone https://github.com/davidmelo04-ctrl/shazam-api-serenity-automation-
cd shazam-api-serenity-automation-
./mvnw.cmd clean verify serenity:aggregate
=======
# shazam-api-serenity-automation-
>>>>>>> a29fb57e06daf6a4882e669082fddfcb3f92bda3
