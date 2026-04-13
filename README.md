# User Validation Project (Java OOP + Exception Handling)

![CI Status](https://github.com/AAntonie/UserValidationSystem/actions/workflows/ci.yml/badge.svg)

## 📌 Obiectiv

- Implementarea unui mic program Java care utilizează concepte OOP (clase, moștenire, metode) și gestiunea excepțiilor.
- Programul procesează și manipulează date folosind structuri de date.
- Tema extinde baza de cod a proiectului, adăugând logica de business necesară.

---

## ✅ Cerințe

### 1. Excepție proprie (Checked Exception) (10p)

- Creează clasa `InvalidUserDataException.java` care moștenește `Exception`.
- Este folosită pentru a semnala date invalide la crearea unui utilizator.

---

### 2. Ierarhie de clase (10p)

- Clasa de bază `User`:
  - `private String username`
  - `private int age`
- Clasa `AdminUser`:
  - moștenește `User`
  - adaugă `private String permissionLevel`

---

### 3. UserRepository (5p)

- Clasă care conține:
  - `private List<User> users = new ArrayList<>();`
- Metoda:
  - `public void addUser(User user)` → adaugă utilizatori în listă

---

### 4. Validare și excepții (15p)

Metoda `addUser` aruncă `InvalidUserDataException` dacă:

- user este `null`
- username este `null` sau < 3 caractere
- age este negativ

Metodă suplimentară:

- `public List<User> getUsers()` → returnează lista de utilizatori

---

### 5. Clasa Main (10p)

- Creează `UserRepository`
- Adaugă utilizatori:
  - User valid ("testuser", 25)
  - AdminUser valid ("admin", 30, "full_access")
  - User cu username invalid ("ab", 22)
  - User cu age negativ ("baduser", -5)
- Fiecare adăugare în try-catch separat
- Catch pentru `InvalidUserDataException` cu mesaj prietenos
- La final afișează toți utilizatorii validați

---

## 🚀 Scop final

Aplicația demonstrează:

- OOP (moștenire, encapsulare)
- Excepții custom (checked exceptions)
- Validare date
- Utilizarea listelor în Java
