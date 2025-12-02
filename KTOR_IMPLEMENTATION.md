# 🌐 Ktor Network Layer - Complete Implementation

## 🎉 Ktor HTTP Client Successfully Added!

Your app now has a complete **Ktor-based networking layer** that works on both Android and iOS!

---

## ✅ What Was Added

### 1. Ktor Dependencies (v3.0.2)

**Added to `gradle/libs.versions.toml`:**
```toml
ktor = "3.0.2"

ktor-client-core = { module = "io.ktor:ktor-client-core" }
ktor-client-content-negotiation = { module = "io.ktor:ktor-client-content-negotiation" }
ktor-client-serialization = { module = "io.ktor:ktor-serialization-kotlinx-json" }
ktor-client-logging = { module = "io.ktor:ktor-client-logging" }
ktor-client-android = { module = "io.ktor:ktor-client-android" }  # Android engine
ktor-client-darwin = { module = "io.ktor:ktor-client-darwin" }   # iOS engine
```

### 2. HTTP Client Configuration

**File:** `HttpClientFactory.kt`

- ✅ **JSON Serialization** - Automatic JSON parsing
- ✅ **Logging** - Request/response logging
- ✅ **Timeouts** - 30-second timeouts
- ✅ **Base URL** - JSONPlaceholder API (https://jsonplaceholder.typicode.com/)

### 3. API Models

Created models for the public JSONPlaceholder API:

- `Post` - Blog posts with id, userId, title, body
- `Comment` - Comments on posts
- `Album` - Photo albums
- `Photo` - Photos with URLs and thumbnails

All models use `@Serializable` for automatic JSON parsing.

### 4. API Service

**File:** `ApiService.kt`

Complete REST API client with methods for:
- GET, POST, PUT, DELETE posts
- Get comments
- Get albums and photos

### 5. Repositories

- `PostRepository` - Manages posts with Result wrapper
- `AlbumRepository` - Manages albums and photos

Both use Flow for reactive data streaming.

### 6. Use Cases

- `GetPostsUseCase` - Fetch all posts
- `GetAlbumsUseCase` - Fetch all albums

### 7. ViewModels

- `PostsViewModel` - Manages posts UI state (Loading/Success/Error)
- `AlbumsViewModel` - Manages albums UI state

### 8. UI Screens

- `PostsScreen` - Displays posts in a scrollable list
- `AlbumsScreen` - Displays albums in a 2-column grid

Both screens have:
- ✅ Loading indicators
- ✅ Error handling with retry
- ✅ Refresh button
- ✅ Beautiful Material 3 design

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│  PostsScreen → PostsViewModel           │
│  AlbumsScreen → AlbumsViewModel         │
└─────────────┬───────────────────────────┘
              │
┌─────────────▼───────────────────────────┐
│            Domain Layer                 │
│  GetPostsUseCase                        │
│  GetAlbumsUseCase                       │
└─────────────┬───────────────────────────┘
              │
┌─────────────▼───────────────────────────┐
│             Data Layer                  │
│  PostRepository                         │
│  AlbumRepository                        │
└─────────────┬───────────────────────────┘
              │
┌─────────────▼───────────────────────────┐
│           Network Layer                 │
│  ApiService → HttpClient                │
│  (Ktor with platform engines)           │
└─────────────────────────────────────────┘
        │                    │
┌───────▼────────┐   ┌───────▼────────┐
│   Android      │   │      iOS       │
│  (OkHttp)      │   │    (Darwin)    │
└────────────────┘   └────────────────┘
```

---

## 🚀 How It Works

### Making API Calls

**Step 1: User opens Posts screen**
```kotlin
PostsScreen → PostsViewModel.init()
```

**Step 2: ViewModel calls use case**
```kotlin
GetPostsUseCase() → PostRepository.getAllPosts()
```

**Step 3: Repository calls API**
```kotlin
ApiService.getPosts() → HttpClient.get("posts")
```

**Step 4: Ktor makes HTTP request**
```
Android: Uses OkHttp engine
iOS: Uses URLSession (Darwin) engine
```

**Step 5: Response flows back**
```
JSON → Kotlin objects → Flow → ViewModel → UI
```

---

## 💡 Code Examples

### Making a GET Request

```kotlin
// In ApiService
suspend fun getPosts(): List<Post> {
    return client.get("posts").body()
}
```

### Making a POST Request

```kotlin
suspend fun createPost(post: Post): Post {
    return client.post("posts") {
        setBody(post)
    }.body()
}
```

### Using in Repository

```kotlin
override fun getAllPosts(): Flow<Result<List<Post>>> = flow {
    try {
        val posts = apiService.getPosts()
        emit(Result.success(posts))
    } catch (e: Exception) {
        emit(Result.failure(e))
    }
}
```

### Using in ViewModel

```kotlin
init {
    viewModelScope.launch {
        getPostsUseCase().collect { result ->
            _uiState.value = result.fold(
                onSuccess = { PostsUiState.Success(it) },
                onFailure = { PostsUiState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}
```

---

## 🎨 UI States

The ViewModels use sealed classes for UI state:

```kotlin
sealed class PostsUiState {
    data object Loading : PostsUiState()
    data class Success(val posts: List<Post>) : PostsUiState()
    data class Error(val message: String) : PostsUiState()
}
```

Benefits:
- ✅ Type-safe state management
- ✅ Exhaustive when expressions
- ✅ Clear loading/success/error flow

---

## 🌐 API Used

**JSONPlaceholder** - Free fake REST API for testing

- **Base URL:** https://jsonplaceholder.typicode.com/
- **Endpoints:**
  - `/posts` - 100 blog posts
  - `/comments` - 500 comments
  - `/albums` - 100 photo albums
  - `/photos` - 5000 photos
  - `/users` - 10 users

This is perfect for testing without needing your own backend!

---

## 🔧 Platform-Specific Engines

### Android - OkHttp
```kotlin
androidMain.dependencies {
    implementation(libs.ktor.client.android)
}
```
Uses **OkHttp** - Industry-standard HTTP client

### iOS - Darwin
```kotlin
iosMain.dependencies {
    implementation(libs.ktor.client.darwin)
}
```
Uses **URLSession** - Apple's native networking

---

## 📱 Permissions

### Android
Added to `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

### iOS
No special permissions needed - networking works by default!

---

## 🎯 Features Demonstrated

### ✅ HTTP Methods
- **GET** - Fetch data
- **POST** - Create data
- **PUT** - Update data
- **DELETE** - Remove data

### ✅ Ktor Features
- **Content Negotiation** - Automatic JSON parsing
- **Logging** - Request/response logs
- **Timeouts** - Prevent hanging requests
- **Base URL** - Centralized configuration

### ✅ Error Handling
- Network errors caught
- User-friendly error messages
- Retry functionality
- Loading states

### ✅ Reactive Programming
- Flow-based data streams
- StateFlow for UI state
- Coroutines for async operations

---

## 🧪 Testing the API

### From the App

1. **Run the app:**
   ```bash
   ./gradlew :composeApp:installDebug  # Android
   # Or open in Xcode for iOS
   ```

2. **Navigate:**
   - Home → "Posts" to see API posts
   - Home → "Albums" to see API albums

3. **Features to try:**
   - Pull to refresh
   - Tap refresh icon
   - Test error handling (turn off internet)

---

## 🔍 Adding Your Own API

### Step 1: Update Base URL

```kotlin
// In HttpClientFactory.kt
defaultRequest {
    url("https://your-api.com/")
}
```

### Step 2: Create Models

```kotlin
@Serializable
data class YourModel(
    val id: Int,
    val name: String
)
```

### Step 3: Add API Methods

```kotlin
// In ApiService.kt
suspend fun getYourData(): List<YourModel> {
    return client.get("your-endpoint").body()
}
```

### Step 4: Create Repository

```kotlin
interface YourRepository {
    fun getData(): Flow<Result<List<YourModel>>>
}

class YourRepositoryImpl(
    private val apiService: ApiService
) : YourRepository {
    override fun getData(): Flow<Result<List<YourModel>>> = flow {
        try {
            val data = apiService.getYourData()
            emit(Result.success(data))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
```

### Step 5: Register in Koin

```kotlin
// In AppModule.kt
singleOf(::YourRepositoryImpl) bind YourRepository::class
```

---

## 🔐 Adding Authentication

### Bearer Token Example

```kotlin
// In HttpClientFactory.kt
install(Auth) {
    bearer {
        loadTokens {
            BearerTokens("your-access-token", "your-refresh-token")
        }
    }
}
```

### API Key Example

```kotlin
defaultRequest {
    header("X-API-Key", "your-api-key")
}
```

---

## 📊 Build Status

| Platform | Status | Engine |
|----------|--------|--------|
| 🤖 **Android** | ✅ SUCCESS | OkHttp |
| 🍎 **iOS Simulator** | ✅ SUCCESS | Darwin (URLSession) |
| 🍎 **iOS Device** | ✅ SUCCESS | Darwin (URLSession) |

---

## 🎓 Key Learnings

### 1. Cross-Platform HTTP
Ktor provides a **unified API** but uses platform-specific engines under the hood.

### 2. Dependency Injection
HttpClient and ApiService are **singletons** shared across the app via Koin.

### 3. Error Handling
Using `Result<T>` wrapper provides type-safe error handling.

### 4. Reactive Streams
Flow makes it easy to observe data changes reactively.

### 5. State Management
Sealed classes + StateFlow = robust UI state management.

---

## 💡 Best Practices Implemented

- ✅ **Repository Pattern** - Abstracts data sources
- ✅ **Use Cases** - Encapsulates business logic
- ✅ **Result Wrapper** - Type-safe error handling
- ✅ **Flow** - Reactive data streams
- ✅ **Sealed Classes** - Type-safe UI states
- ✅ **Koin DI** - Manages dependencies
- ✅ **Clean Architecture** - Clear separation of concerns

---

## 📚 Resources

- **Ktor Docs:** https://ktor.io/docs/client.html
- **JSONPlaceholder:** https://jsonplaceholder.typicode.com/
- **Kotlinx Serialization:** https://github.com/Kotlin/kotlinx.serialization

---

## 🚀 Next Steps

### Add More Features

1. **Caching:**
   ```kotlin
   // Add Room or SQLDelight for offline support
   ```

2. **Pagination:**
   ```kotlin
   suspend fun getPosts(page: Int, limit: Int): List<Post>
   ```

3. **File Upload:**
   ```kotlin
   client.post("upload") {
       setBody(MultiPartFormDataContent(...))
   }
   ```

4. **WebSockets:**
   ```kotlin
   client.webSocket("wss://your-api.com/socket") {
       // Real-time communication
   }
   ```

---

## 🎉 Success!

You now have:

✅ **Ktor HTTP Client** working on Android & iOS  
✅ **REST API Integration** with JSONPlaceholder  
✅ **Clean Architecture** with proper layers  
✅ **Error Handling** with Result wrapper  
✅ **Reactive UI** with Flow & StateFlow  
✅ **Koin DI** for network dependencies  
✅ **Beautiful UI** showing real API data  

**Your app can now communicate with any REST API!** 🌐🚀

---

*Last Updated: Ktor 3.0.2 successfully integrated*  
*Works on: Android (OkHttp) | iOS (Darwin/URLSession)*



