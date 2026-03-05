# GitHub Activity CLI

A simple command line interface (CLI) application that fetches and displays the recent activity of a GitHub user.

## Features

- Fetches recent public activity of any GitHub user
- Displays activity in a readable format in the terminal
- Handles invalid usernames and API errors

## Technologies

- Java 21
- GitHub REST API
- Java HttpClient

## Usage

- Compile the project:

```bash
javac -d out src/*.java
```

- Run the program:

```bash
java -cp out githubCLI
```

- Example

```bash
java -cp out githubCLI nombredeusuario
```

- Example output:

```bash
Pushed 3 commits to nombredeusuario/developer-roadmap
Opened a new issue in nombredeusuario/developer-roadmap
Starred nombredeusuario/developer-roadmap
```

### API Used

https://api.github.com/users/<username>/events

#### roadmap.sh

https://roadmap.sh/projects/github-user-activity
