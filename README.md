# Import de clients avec Spring Batch

Au démarrage, le job lit `src/main/resources/clients.csv`, normalise les noms et prénoms puis écrit les clients en base. Deux étapes supplémentaires comptent les lignes et produisent `rapport-clients.pdf`.

## Exécution sous Windows

JDK 17 avec `JAVA_HOME` configuré, PowerShell et accès à Maven Central au premier lancement. Spring Boot 4.1.2, Spring Batch JDBC, H2, Lombok et iText 5.5.13.3.

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

## Vérifications effectuées

Le test démarre l’application, compare les trois lignes de H2 au CSV et contrôle les trois étapes terminées. Il lit le PDF et vérifie un total de trois clients.

Pour inspecter la table, ouvrir http://localhost:8080/h2-console avec `jdbc:h2:mem:testdb`, utilisateur `sa` et mot de passe vide. Exécuter `SELECT * FROM CLIENTS ORDER BY ID`.
