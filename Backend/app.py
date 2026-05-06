from flask import Flask, request, jsonify
from flask_cors import CORS
import hashlib
import sqlite3

app = Flask(__name__)

# Enable CORS
CORS(app)

# Database connection
conn = sqlite3.connect('users.db', check_same_thread=False)
cursor = conn.cursor()

# Create table
cursor.execute('''
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    email TEXT UNIQUE,
    password TEXT
)
''')
conn.commit()


# 🔐 SIGNUP
@app.route('/signup', methods=['POST'])
def signup():
    try:
        data = request.get_json()

        name = data.get('name')
        email = data.get('email')
        password = data.get('password')

        if not name or not email or not password:
            return jsonify({"message": "All fields are required"}), 400

        hashed_password = hashlib.sha256(password.encode()).hexdigest()

        cursor.execute(
            "INSERT INTO users (name, email, password) VALUES (?, ?, ?)",
            (name, email, hashed_password)
        )
        conn.commit()

        return jsonify({"message": "Signup successful"})

    except sqlite3.IntegrityError:
        return jsonify({"message": "User already exists"}), 400

    except Exception as e:
        return jsonify({"message": str(e)}), 500


# 🔐 LOGIN
@app.route('/login', methods=['POST'])
def login():
    try:
        data = request.get_json()

        email = data.get('email')
        password = data.get('password')

        if not email or not password:
            return jsonify({"message": "Email and password required"}), 400

        hashed_password = hashlib.sha256(password.encode()).hexdigest()

        cursor.execute(
            "SELECT * FROM users WHERE email=? AND password=?",
            (email, hashed_password)
        )

        user = cursor.fetchone()

        if user:
            return jsonify({
                "message": "Login successful",
                "user": user[1]
            })
        else:
            return jsonify({"message": "Invalid credentials"}), 401

    except Exception as e:
        return jsonify({"message": str(e)}), 500


# 🧠 TEMP ANALYZE (dummy response)
@app.route('/analyze', methods=['POST'])
def analyze():
    return jsonify({
        "shade": "A2",
        "confidence": "90%",
        "message": "Dummy analysis (CV disabled)"
    })


# 🟢 HOME
@app.route('/')
def home():
    return "Find Your Perfect Shade Backend Running"


# ▶ RUN
if __name__ == '__main__':
    app.run(host='127.0.0.1', port=5000, debug=True)