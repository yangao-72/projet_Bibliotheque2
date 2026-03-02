# Library Management System - TODO List

## Phase 1: Database Setup ✅ COMPLETED
- [x] Create PostgreSQL database schema
- [x] Create tables: livres, membres, emprunts
- [ ] Test database connection (Requires PostgreSQL installation)

## Phase 2: Core Java Classes (POO) ✅ COMPLETED
- [x] Create Person abstract class (base for inheritance)
- [x] Create Book class (Livre) extending Person
- [x] Create Member class (Membre) extending Person
- [x] Create Borrowing class (Emprunt)
- [x] Implement encapsulation (private attributes, getters/setters)
- [x] Implement polymorphism (afficherDetails() method)
- [x] Use collections (ArrayList, HashMap)

## Phase 3: Database Layer (DAO) ✅ COMPLETED
- [x] Create DBConnection utility class
- [x] Create LivreDAO (BookDAO)
- [x] Create MembreDAO (MemberDAO)
- [x] Create EmpruntDAO (BorrowingDAO)

## Phase 4: Application Logic ✅ COMPLETED
- [x] Create main Menu class with interactive interface
- [x] Implement book management (add, modify, delete, search)
- [x] Implement member management (register, delete, search)
- [x] Implement borrowing management (borrow, return, penalties)
- [x] Implement search functionality (by title, author, category)

## Phase 5: Polish and Documentation ✅ COMPLETED
- [x] Add comprehensive comments to all classes
- [x] Create README.md with full documentation
- [ ] Set up GitHub repository (Manual step required)
- [ ] Test the entire system (Requires PostgreSQL)

## Project Structure ✅ CREATED:
```
projet_Bibliotheque2/
├── src/
│   ├── main/
│   │   └── BibliothequeApp.java
│   ├── models/
│   │   ├── Person.java
│   │   ├── Livre.java
│   │   ├── Membre.java
│   │   └── Emprunt.java
│   ├── dao/
│   │   ├── DBConnection.java
│   │   ├── LivreDAO.java
│   │   ├── MembreDAO.java
│   │   └── EmpruntDAO.java
│   └── utils/
│       └── Menu.java
├── database/
│   └── schema.sql
├── lib/
│   └── (PostgreSQL JDBC driver)
├── README.md
├── compile_and_run.sh
└── TODO.md
```

## Next Steps (After PostgreSQL Setup):
1. Download PostgreSQL JDBC driver to lib/
2. Execute database/schema.sql in PostgreSQL
3. Update DBConnection.java with your PostgreSQL credentials
4. Run: ./compile_and_run.sh
5. Push to GitHub


