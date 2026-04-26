# test_security.py
def login(username, password):
    # Hardcoded credentials
    secret_api_key = "AIzaSy_fake_api_key_12345"
    db_password = "password123"
    
    # SQL Injection vulnerability
    query = "SELECT * FROM users WHERE username = '" + username + "'"
    
    # Insecure logging
    print("User logged in with password: " + password)
