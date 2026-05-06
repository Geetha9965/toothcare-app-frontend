# ==============================
# CUSTOMER CHURN PREDICTION
# ==============================

# 🔹 Step 1: Import Libraries
import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
import seaborn as sns

from sklearn.model_selection import train_test_split
from sklearn.preprocessing import LabelEncoder, StandardScaler
from sklearn.linear_model import LogisticRegression
from sklearn.metrics import accuracy_score, confusion_matrix, classification_report


# 🔹 Step 2: Load Dataset
# Make sure your file is in correct path
df = pd.read_csv("data/churn_data.csv")

print("\n===== DATASET PREVIEW =====")
print(df.head())


# 🔹 Step 3: Data Preprocessing

# Handle missing values
df.fillna(df.mean(numeric_only=True), inplace=True)

# Remove duplicates
df.drop_duplicates(inplace=True)

# Convert categorical columns to numeric
le = LabelEncoder()
for col in df.select_dtypes(include='object').columns:
    df[col] = le.fit_transform(df[col])


# 🔹 Step 4: Split Features and Target
X = df.drop("Churn", axis=1)
y = df["Churn"]


# 🔹 Step 5: Train-Test Split
X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42
)


# 🔹 Step 6: Feature Scaling
sc = StandardScaler()
X_train = sc.fit_transform(X_train)
X_test = sc.transform(X_test)


# 🔹 Step 7: Train Model
model = LogisticRegression(max_iter=1000)   # avoids convergence error
model.fit(X_train, y_train)


# 🔹 Step 8: Prediction
y_pred = model.predict(X_test)


# 🔹 Step 9: Display Outputs
print("\n===== MODEL OUTPUT =====")

# Accuracy
print("\n✔ Accuracy:")
print(accuracy_score(y_test, y_pred))

# Confusion Matrix
print("\n✔ Confusion Matrix:")
cm = confusion_matrix(y_test, y_pred)
print(cm)

# Classification Report
print("\n✔ Classification Report:")
print(classification_report(y_test, y_pred))


# 🔹 Step 10: Plot Confusion Matrix
plt.figure()
sns.heatmap(cm, annot=True, fmt='d', cmap='Blues')
plt.title("Confusion Matrix")
plt.xlabel("Predicted")
plt.ylabel("Actual")
plt.show()


# 🔹 Step 11: Churn Distribution Graph
plt.figure()
sns.countplot(x='Churn', data=df)
plt.title("Churn Distribution")
plt.show()