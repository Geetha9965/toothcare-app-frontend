# 🧑💻 1️⃣ WHERE TO RUN THE CODE

## ✅ You run backend in **VS Code Terminal**

### 🔹 Steps:

1. Open your project in **VS Code**
2. Go to **Terminal → New Terminal**
3. Move to backend folder:

```bash
cd backend
```

4. Run your app:

```bash
python app.py
```

---

### ✅ Output should be:

```
Running on http://127.0.0.1:5000
```

👉 This means your backend is running

---

### 🔹 How it works:

* Backend runs on: `http://127.0.0.1:5000`
* Frontend (HTML) sends request to it

---

# 🌐 2️⃣ HOW FRONTEND CONNECTS TO BACKEND

In your JS file:

```js
fetch("http://127.0.0.1:5000/login", {...})
```

👉 This line connects frontend → backend

---

# 🗄️ 3️⃣ DATABASE CONNECTION (IMPORTANT)

Right now your code uses a SQLite Database, which creates a `users.db` file automatically.

👉 Why SQLite?
* No installation needed
* Works inside your project
* Perfect for final year

---

# 🎯 NOW WHAT HAPPENS

✔ User signs up → stored in database (`users.db`)
✔ User logs in → checked from database
✔ Data saved permanently

---

# 🧠 SIMPLE FLOW

```
Frontend (HTML/JS)
        ↓
Backend (Flask)
        ↓
Database (SQLite)
```

---

# 🎓 VIVA LINE

> “We use SQLite database to store user credentials securely and retrieve them during authentication.”
