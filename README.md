# Store Management System

A Java servlet and JSP web application for store management: product inventory, customer accounts and purchase records, backed by a Microsoft Access database.

## Overview

Store Management System is a Jakarta EE web application (servlets and JSP pages) that runs on Apache Tomcat. It has two sides: an admin portal for managing users, products and purchases and viewing a purchase report, and a customer side where registered users log in, browse and search products, place purchases and update their profile. Data is stored in a single Microsoft Access file (`StoreManagement.accdb`) accessed through the UCanAccess JDBC driver, so no separate database server is needed.

## Features

- Admin login that opens the admin dashboard with links to Users, Products, Purchases and Reports.
- User management: add, view, search (by CNIC), update and delete users.
- Product management: add, view, search by name, update and delete products (id, name, category, description, price, stock).
- Purchase management: add, view, search, update and delete purchase records (CNIC, person name, address, product name, quantity, amount).
- Purchase report page that lists product name, quantity, person name and total amount for every purchase.
- Customer registration and login.
- Customer page with a product listing, product search and a purchase form.
- Customer profile update.

## Tech stack

- Java (project source level 20)
- Jakarta Servlet API and JSP, running on Apache Tomcat (NetBeans "10-web" Jakarta EE platform)
- Microsoft Access database (`.accdb`) accessed through UCanAccess 5.0.1 (with Jackcess, HSQLDB, Commons Lang and Commons Logging)
- Plain HTML and CSS front end
- Apache Ant build (NetBeans web application project)

## Project structure

```
StoreManagement.accdb        Microsoft Access database file
build.xml                    Ant build entry point (NetBeans)
nbproject/                   NetBeans project configuration
src/
  conf/MANIFEST.MF           Manifest
  java/Backend/              Servlets, DAM (data access) classes, model classes, DB connector
web/
  *.jsp                      Pages: login, register, admin dashboard, users, products, purchases, report, update forms
  CSS/                       Stylesheets
  Pictures/                  Images used by the pages
  META-INF/context.xml       Tomcat context (path /StoreManagement)
  WEB-INF/lib/               UCanAccess and its dependency jars
build/                       Compiled output committed from a previous build
dist/StoreManagement.war     Prebuilt WAR
```

Key classes in `src/java/Backend/`: `MSAccessDBConnector` (JDBC connection), `UserDAM`, `ProductDAM`, `PurchaseDAM`, `LoginDAM` (data access), `User`, `Product`, `Purchase` (models), and one servlet per action such as `LoginServlet`, `AdminLoginServlet`, `AddProductServlet`, `SearchProductServlet`, `PurchaseProductServlet`.

## Prerequisites

- JDK 20 or newer
- Apache Tomcat 10 or newer (Jakarta namespace, `jakarta.servlet`)
- NetBeans with Java Web support (recommended), or Apache Ant to build from the command line
- The UCanAccess jars, which are already included under `web/WEB-INF/lib/`
- Microsoft Access is not required; UCanAccess reads the `.accdb` file directly

## Database setup

The repository ships the database as `StoreManagement.accdb`; there is no SQL script. The code queries these tables:

- `User` (cnic, fullName, username, password, email, dob, country)
- `Admin` (username, password)
- `Product` (productId, productName, category, description, price, stock)
- `Purchase` (id, cnic, personName, address, productName, quantity, amount)

The JDBC URL is hard-coded in `src/java/Backend/MSAccessDBConnector.java` as an absolute Windows path to the `.accdb` file. Before running, edit `DATABASE_URL` to point to the location of `StoreManagement.accdb` on your machine, for example `jdbc:ucanaccess:///path/to/StoreManagement.accdb`, then rebuild.

## How to build and run

With NetBeans:

1. Open the repository folder as a NetBeans project.
2. Register an Apache Tomcat 10+ server in NetBeans.
3. Fix the `DATABASE_URL` path as described above.
4. If NetBeans reports missing library references, re-add the jars from `web/WEB-INF/lib/` to the project classpath (the saved references point to a local Windows folder).
5. Run the project.

With a prebuilt WAR:

1. Update `DATABASE_URL`, rebuild the project to regenerate `dist/StoreManagement.war`.
2. Copy the WAR into Tomcat's `webapps/` directory and start Tomcat.

Open `http://localhost:8080/StoreManagement/` (the context path comes from `web/META-INF/context.xml`).

## Usage

Customer flow:

1. Open the root page and log in, or use Register to create an account.
2. After login you land on the customer page, where you can browse and search products and submit a purchase.
3. Use Update Profile to change your account details.

Admin flow:

1. Open `AdminLogin.jsp` and sign in with an admin account stored in the `Admin` table.
2. From the dashboard, open Users, Products or Purchases to add, search, edit and delete records.
3. Open Report to see the purchase summary table.
