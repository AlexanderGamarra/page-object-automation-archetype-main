# Repository Description

This repository contains personal projects about the pattern page object.

# CONTINUOUS TESTING

Proyecto de equipo Testing QA y Autonatizadores QA

## Getting Started
Con las siguientes instrucciones logrará el correcto
funcionamiento del proyecto en su máquina local para fines de desarrollo y prueba.

### Prerequisites
Lo que necesita para instalar el software:

* Java SDK 8.x or higher
* Maven 3.x or higher

### Building & Testing
Realizar la ejecución de los siguientes comandos:

xattr -d com.apple.quarantine /usr/local/bin/chromedriver

```
mvn clean            # Clean project
mvn test             # Build & run tests (no integration test)
mvn verify           # Build, run integration test and run static code validation

# Use this for tag execution
mvn clean verify -Dcucumber.filter.tags=@web

```

## Built With
El proyecto usa las siguientes librerias para el Build y Test:

* [Maven](https://maven.apache.org/) - Gestor de dependencias
* [RestAssured](https://github.com/rest-assured/rest-assured/wiki/Usage) - Test API REST
* [SerenityBDD](http://www.thucydides.info/docs/serenity/#first-steps) - Librería SerenityBDD
* [PMD](https://pmd.github.io/latest/pmd_rules_java.html) - Analizador de código estático
* [Spotbugs](https://find-sec-bugs.github.io/bugs.htm) - Analizador de seguridad en código

## Run Tag
mvn test verify -Dcucumber.filter.tags=@NAME



## Clone a repository

Use these steps to clone from SourceTree, our client for using the repository command-line free. Cloning allows you to work on your files locally. If you don't yet have SourceTree, [download and install first](https://www.sourcetreeapp.com/). If you prefer to clone from the command line, see [Clone a repository](https://confluence.atlassian.com/x/4whODQ).

1. You’ll see the clone button under the **Source** heading. Click that button.
2. Now click **Check out in SourceTree**. You may need to create a SourceTree account or log in.
3. When you see the **Clone New** dialog in SourceTree, update the destination path and name if you’d like to and then click **Clone**.
4. Open the directory you just created to see your repository’s files.

Now that you're more familiar with your Bitbucket repository, go ahead and add a new file locally. You can [push your change back to Bitbucket with SourceTree](https://confluence.atlassian.com/x/iqyBMg), or you can [add, commit,](https://confluence.atlassian.com/x/8QhODQ) and [push from the command line](https://confluence.atlassian.com/x/NQ0zDQ).

---
## Run a Test

Use the next steps.

1. Build and compile project.
2. Copy this sentence **gradle test -Dcucumber.options="-tags @tagName"** in the console.
3. Replace variable **@tagName** for the scenario tag name.
4. Run command line.
5. You can view serenity report in path **target/site/serenity/index.html**



##Authors

**Alexander Giovanni Gamarra Tafur**

