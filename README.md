# Gestion des étudiants — Spring MVC + **Thymeleaf** + JPA/Hibernate + PostgreSQL

Mini-application **3/3** de la série Spring MVC. Même domaine (CRUD étudiants,
persistance PostgreSQL via JPA/Hibernate), mais la couche vue utilise le moteur
de templates moderne **Thymeleaf** à la place des JSP.

---

## 1. JSP vs Thymeleaf

| | JSP (apps 1 & 2) | Thymeleaf (app 3) |
|---|---|---|
| Emplacement | `WEB-INF/views/*.jsp` | `resources/templates/*.html` |
| Nature | fichiers JSP compilés | **HTML pur** (ouvrables dans un navigateur) |
| Syntaxe | balises JSTL `<c:forEach>` | attributs `th:each`, `th:text`, `th:href` |
| Liaison formulaire | champs `name="..."` | `th:object` + `th:field` |

L'avantage de Thymeleaf : les templates sont du **HTML valide** (prototypage
possible sans serveur) et l'intégration avec Spring est très fluide.

## 2. Configuration Thymeleaf (`WebConfig`)

Trois beans forment la chaîne de rendu :

```java
// 1) Où trouver les templates
@Bean
public SpringResourceTemplateResolver templateResolver() {
    var r = new SpringResourceTemplateResolver();
    r.setApplicationContext(applicationContext);
    r.setPrefix("classpath:/templates/");
    r.setSuffix(".html");
    r.setTemplateMode("HTML");
    return r;
}

// 2) Le moteur de rendu
@Bean
public SpringTemplateEngine templateEngine() {
    var e = new SpringTemplateEngine();
    e.setTemplateResolver(templateResolver());
    return e;
}

// 3) Le view resolver relié à Spring MVC
@Override
public void configureViewResolvers(ViewResolverRegistry registry) {
    var resolver = new ThymeleafViewResolver();
    resolver.setTemplateEngine(templateEngine());
    registry.viewResolver(resolver);
}
```

> Dépendance clé : `org.thymeleaf:thymeleaf-spring5:3.0.15.RELEASE`.

## 3. Les templates

### Fragments réutilisables (`fragments/layout.html`)
```html
<head th:fragment="head(titre)"> ... <title th:text="${titre}"></title> ... </head>
<nav th:fragment="navbar"> ... menu ... </nav>
<footer th:fragment="footer"> ... </footer>
```

### Boucle sur la liste (`list.html`)
```html
<tr th:each="e : ${etudiants}">
    <td><code th:text="${e.matricule}"></code></td>
    <td th:text="${e.nom}"></td>
    <td><span class="badge bg-info text-dark" th:text="${e.filiere}"></span></td>
    <td>
        <a th:href="@{/etudiants/edit/{id}(id=${e.id})}" class="btn btn-sm btn-outline-warning">Modifier</a>
    </td>
</tr>
```

### Formulaire lié à l'objet (`form.html`)
```html
<form th:action="@{/etudiants/save}" th:object="${etudiant}" method="post">
    <input type="text" th:field="*{matricule}"/>
    <input type="text" th:field="*{nom}"/>
    ...
</form>
```
`th:field="*{nom}"` génère automatiquement `name`, `id` et `value` à partir de
la propriété `nom` du DTO `etudiant`.

## 4. Le reste (identique aux apps 1 & 2)

Entité `Etudiant`, DAO JPA (`EntityManager`), service métier, `PersistenceConfig`
(DataSource PostgreSQL + Hibernate) : la persistance est réelle.

## 5. Captures d'écran

### Liste
![Liste](docs/screenshots/01-liste.png)

### Formulaire
![Formulaire](docs/screenshots/02-formulaire.png)

## 6. Installation

1. `CREATE DATABASE gestion_etudiants;` (table créée par Hibernate, cf `docs/schema.sql`)
2. Adapter `src/main/resources/db.properties`
3. `mvn clean package`
4. Déployer `target/springmvc-thymeleaf.war` sur Tomcat 9
5. <http://localhost:8080/springmvc-thymeleaf/etudiants>

## 7. Arborescence
```
springmvc-thymeleaf/
├── pom.xml                                   (dépendance thymeleaf-spring5)
├── src/main/java/.../config/WebConfig.java   (chaîne Thymeleaf)
├── src/main/resources/templates/{list.html, form.html, fragments/layout.html}
└── src/main/webapp/resources/css/style.css
```

---

## 🐳 Lancer avec Docker (test rapide, sans rien installer)

Pré-requis : **Docker Desktop**. À la racine du projet :

```bash
docker compose up --build
```

Cela démarre **PostgreSQL** + le serveur applicatif, construit et déploie l'app.
La table est créée automatiquement par Hibernate au démarrage.

➡️  **http://localhost:8080/etudiants**

Pour arrêter : `Ctrl+C` puis `docker compose down` (ajouter `-v` pour effacer la base).
