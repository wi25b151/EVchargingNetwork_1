# EV Charging Network

## Project Overview

EV Charging Network is a Java application for managing electric vehicle charging sites and prepaid customer accounts. Each charging station represents one physical site with its own charging points.

## Features

- Create and list charging stations with a unique ID, name and site description.
- Create charging points at existing stations and view their AC or DC mode and operating status.
- Create customer accounts with a zero balance and retrieve them by unique customer ID.

## Technology Stack

- Java (release 17, tested with OpenJDK 27) and Apache Maven
- Cucumber, Gherkin, JUnit Platform and AssertJ
- Modelio 6.2 for UML class diagrams

## Development Status

The current MVP (IA6) stores data in memory and demonstrates the three features in a console application. Six Cucumber scenarios cover creation and retrieval. Station pricing, charging sessions, balance top-ups, network monitoring and transaction history are planned for later releases.

## Assignments

| Assignment | Deliverables |
| --- | --- |
| FA1 | [Glossary](docs/assignments/01_Define_the_Story/Glossary-Group1.pdf) · [Source](docs/assignments/01_Define_the_Story/sources/Glossary-Group1.html) |
| IA2 | [User story maps](docs/assignments/01_Define_the_Story/User-Story-Mapping-MVP_1.pdf) · [Source](docs/assignments/01_Define_the_Story/sources/User-Story-Mapping-MVP_1.html) |
| FA3 | [Epics and user stories](docs/assignments/01_Define_the_Story/Epics-UserStories_1.pdf) · [Source](docs/assignments/01_Define_the_Story/sources/Epics-UserStories_1.html) |
| FA4 | [Repository](https://github.com/wi25b151/EVchargingNetwork_1) · [GitHub Issues](https://github.com/wi25b151/EVchargingNetwork_1/issues) · [Kanban board](https://github.com/users/wi25b151/projects/7) |
| FA5 | [Domain model](docs/assignments/02_Develop_the_Requirements_Part1/Domain-Model_1.pdf) · [Editable Modelio project (ZIP)](docs/assignments/02_Develop_the_Requirements_Part1/Modelio-Project_1.zip) |
| IA6 | [Maven project with source code and tests (ZIP)](docs/assignments/02_Develop_the_Requirements_Part1/Project-MVP1_1.zip) |
