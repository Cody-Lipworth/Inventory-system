# Product & Sales Management System

A Java Swing desktop application for managing products, customers, and sales, backed by a Microsoft Access database. Users log in as either an **admin** or a **customer**, with different capabilities for each role.

Built as my Practical Assessment Task (PAT) for 2025.

## Features

**Authentication & accounts**
- Sign up, log in, and change password
- Passwords are salted and hashed with SHA-256 (never stored in plain text)
- Role-based access: separate admin and customer experiences

**Admin**
- Add, edit, and remove products
- View and manage customer accounts
- View sales records

**Customer**
- Browse available products
- Place orders and record sales
- View and edit their own profile

**Throughout**
- Input validation on product details, user details, and sales (see `Validation.java`)
- All data persisted to an Access database via JDBC (UCanAccess)

## Tech stack

- **Java 17** with **Swing** for the UI
- **Microsoft Access** (`.accdb`) for storage
- **UCanAccess 5.0.0** JDBC driver (with Jackcess, HSQLDB, and Apache Commons dependencies)
- **JGoodies Forms** for layout
- Originally built in Eclipse with WindowBuilder

## Project structure

```
pat-inventory-system/
├── src/pat/
│   ├── LoginScreen.java            # Entry point
│   ├── SignUpScreen.java
│   ├── ChangePasswordScreen.java
│   ├── AdminMainScreen.java        # Admin screens
│   ├── AdminCustomerScreen.java
│   ├── AdminEditCustomerScreen.java
│   ├── AdminSaleScreen.java
│   ├── AddProductScreen.java
│   ├── EditProductScreen.java
│   ├── CustomerMainScreen.java     # Customer screens
│   ├── CustomerViewProductsScreen.java
│   ├── CustomerAddSaleScreen.java
│   ├── CustomerOrderScreen.java
│   ├── UserEditProfileScreen.java
│   ├── ProductScreen.java / ProductInfoScreen.java
│   ├── DBConnect.java              # JDBC connection wrapper
│   ├── SqlCode.java                # SQL query/update methods
│   ├── PasswordSecurity.java       # Salt + SHA-256 hashing
│   ├── Validation.java             # Input validation rules
│   ├── User.java / UserArray.java  # Model classes
│   ├── Product.java / ProductArray.java
│   └── Sales.java / SaleArray.java
├── lib/                            # Bundled dependency jars
├── database/
│   └── PATDB_Cody.accdb            # Access database (sample data)
├── README.md
└── LICENSE
```

## Requirements

- **JDK 17** or newer
- The jars in `lib/` (all included) — no separate install needed

## Build & run

The app connects to the database by the bare filename `PATDB_Cody.accdb`, so it must run from a directory where that file is present. The simplest approach is to copy the database into the working directory before running.

From the project root:

```bash
# 1. Compile
javac -cp "lib/*" -d bin src/pat/*.java

# 2. Put the database where the app expects it (current directory)
cp database/PATDB_Cody.accdb .

# 3. Run (LoginScreen is the entry point)
# Linux / macOS:
java -cp "bin:lib/*" pat.LoginScreen
# Windows:
java -cp "bin;lib/*" pat.LoginScreen
```

The classpath separator is `:` on Linux/macOS and `;` on Windows.

### Opening in Eclipse

Import as an existing project, add every jar in `lib/` to the build path, and keep `PATDB_Cody.accdb` in the project root. Run `LoginScreen` as a Java Application.

## Test credentials

The sample database ships with these accounts so you can log in and try both roles:

| Role     | Email                 | Password    |
|----------|-----------------------|-------------|
| Customer | Louis@gmail.com       | Louis1234!  |
| Admin    | cody@lipworth.co.za   | Cody1234!   |

## Notes

- The included database ships with sample accounts and products so the app runs out of the box.
- SQL statements are built by string concatenation in `SqlCode.java`. This works for the assessment, but a production version would use parameterised `PreparedStatement` queries to guard against SQL injection — a natural next improvement.

## What this demonstrates

- A multi-screen desktop application with role-based navigation
- Database integration from Java via JDBC
- Secure password storage (salting + hashing rather than plaintext)
- Separation of concerns: models, validation, SQL, and UI in distinct classes
- Working with third-party libraries and managing dependencies

## License

Released under the MIT License. See [LICENSE](LICENSE).
