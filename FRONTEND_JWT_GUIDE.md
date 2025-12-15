# Frontend JWT Implementation Guide

## Backend Changes Completed ✅

1. **JwtAuthenticationFilter** - Validates JWT tokens from Authorization header
2. **SecurityConfig** - Stateless sessions + JWT filter integration
3. **Login Response** - Returns JSON format with token
4. **Error Handling** - Proper validation and error messages

---

## Frontend Implementation

### 1. Login Request (Updated Format)

```javascript
// Login.jsx or similar
const handleLogin = async (username, password) => {
  try {
    const response = await fetch('http://localhost:8080/users/Login', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({ username, password })
    });

    if (!response.ok) {
      const errorData = await response.json();
      throw new Error(errorData.error || 'Login failed');
    }

    // ✅ NEW: Parse JSON response
    const data = await response.json();
    
    // ✅ Store token from JSON
    localStorage.setItem('token', data.token);
    localStorage.setItem('username', data.username);
    
    console.log(data.message); // "Login successful"
    
    // Redirect to dashboard or home
    navigate('/dashboard');
    
  } catch (error) {
    console.error('Login error:', error.message);
    alert(error.message);
  }
};
```

### 2. Protected API Calls (With JWT Token)

```javascript
// AddBook.jsx or any protected endpoint
useEffect(() => {
  const fetchBooks = async () => {
    try {
      const token = localStorage.getItem('token');
      
      if (!token) {
        console.error('No token found - user not logged in');
        navigate('/login');
        return;
      }

      const response = await fetch('http://localhost:8080/books/getBooks', {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`  // ✅ REQUIRED: Bearer format
        }
      });

      if (response.status === 401 || response.status === 403) {
        console.error('Token expired or invalid');
        localStorage.removeItem('token');
        navigate('/login');
        return;
      }

      if (!response.ok) {
        throw new Error('Failed to fetch books');
      }

      const data = await response.json();
      setBooks(data);
      
    } catch (error) {
      console.error('Error fetching books:', error);
    }
  };

  fetchBooks();
}, []);
```

### 3. Add Book (POST Example)

```javascript
const handleAddBook = async (bookData) => {
  try {
    const token = localStorage.getItem('token');
    
    if (!token) {
      navigate('/login');
      return;
    }

    const response = await fetch('http://localhost:8080/books/addBook', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(bookData)
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.error || 'Failed to add book');
    }

    const result = await response.json();
    console.log('Book added:', result);
    
  } catch (error) {
    console.error('Error:', error.message);
  }
};
```

### 4. Logout Implementation

```javascript
const handleLogout = () => {
  localStorage.removeItem('token');
  localStorage.removeItem('username');
  navigate('/login');
};
```

### 5. Protected Route Component (Optional)

```javascript
// ProtectedRoute.jsx
import { Navigate } from 'react-router-dom';

const ProtectedRoute = ({ children }) => {
  const token = localStorage.getItem('token');
  
  if (!token) {
    return <Navigate to="/login" replace />;
  }
  
  return children;
};

export default ProtectedRoute;

// Usage in App.jsx
<Route path="/add-book" element={
  <ProtectedRoute>
    <AddBook />
  </ProtectedRoute>
} />
```

---

## API Response Formats

### Login Success (200 OK)
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "john_doe",
  "message": "Login successful"
}
```

### Login Error (401 Unauthorized)
```json
{
  "error": "Invalid username or password"
}
```

### Validation Error (400 Bad Request)
```json
{
  "error": "Username is required"
}
```

### Token Expired/Invalid (401)
- No body returned, just HTTP 401 status
- Frontend should redirect to login

---

## Testing Steps

1. **Start Backend**: Run Spring Boot app on `http://localhost:8080`
2. **Login**: Test login endpoint, check console for token
3. **Copy Token**: Save token from localStorage
4. **Test Protected Endpoint**: Use token in Authorization header
5. **Check Console**: Backend logs JWT validation messages

---

## Troubleshooting

### Still Getting CORS Errors?
- Check backend is running on port 8080
- Verify frontend is on localhost:5173
- Clear browser cache and restart both servers

### 401/403 Errors?
- Verify token is in localStorage: `localStorage.getItem('token')`
- Check Authorization header format: `Bearer <token>` (note the space)
- Check backend console for JWT validation logs

### Token Not Working?
- Token expires after 1 hour
- Login again to get a new token
- Check backend logs for validation errors

---

## Backend Configuration

- **CORS Origins**: `http://localhost:5173`, `https://poetry-management-spring-boot.vercel.app`
- **Token Expiration**: 1 hour
- **Public Endpoints**: `/users/Login`, `/users/Signup`
- **Protected Endpoints**: Everything else (requires JWT)
