# UPSC Learning Platform - Backend API Documentation

## Base URL
```
http://localhost:8080
```

## Authentication
All endpoints (except login/register) require a JWT token in the Authorization header:
```
Authorization: Bearer <your_jwt_token>
```

---

## 1. AUTHENTICATION ENDPOINTS

### 1.1 Teacher Registration
**POST** `/api/auth/teacher/register`

**Request Body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "mobile": "9876543210",
  "password": "password123",
  "district": "Mumbai",
  "taluka": "Andheri",
  "city": "Mumbai",
  "organization": "ABC Coaching Center"
}
```

**Response:**
```json
"Teacher registered successfully. Waiting for admin approval."
```

---

### 1.2 Teacher Login
**POST** `/api/auth/teacher/login`

**Request Body:**
```json
{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "role": "TEACHER"
}
```

---

### 1.3 Admin Login
**POST** `/api/admin/login`

**Request Body:**
```json
{
  "email": "admin@example.com",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "role": "ADMIN"
}
```

---

## 2. ADMIN ENDPOINTS

### 2.1 Register Admin
**POST** `/api/admin/register`

**Request Body:**
```json
{
  "name": "Super Admin",
  "email": "admin@example.com",
  "password": "admin123",
  "mobile": "9876543210"
}
```

**Response:**
```json
"Admin registered successfully"
```

---

### 2.2 Get Pending Teachers
**GET** `/api/admin/teachers/pending`

**Response:**
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "mobile": "9876543210",
    "status": "PENDING"
  }
]
```

---

### 2.3 Approve Teacher
**PUT** `/api/admin/teachers/{teacherId}/approve`

**Response:**
```json
"Teacher approved successfully"
```

---

### 2.4 Reject Teacher
**PUT** `/api/admin/teachers/{teacherId}/reject`

**Response:**
```json
"Teacher rejected"
```

---

### 2.5 Create Class
**POST** `/api/admin/classes`

**Request Body:**
```json
{
  "name": "Class 10",
  "description": "Tenth Standard"
}
```

**Response:**
```json
{
  "id": 1,
  "name": "Class 10",
  "description": "Tenth Standard"
}
```

---

### 2.6 Create Subject
**POST** `/api/admin/subjects`

**Request Body:**
```json
{
  "name": "Mathematics",
  "description": "Math Subject",
  "classId": 1
}
```

**Response:**
```json
{
  "id": 1,
  "name": "Mathematics",
  "description": "Math Subject"
}
```

---

### 2.7 Get All Classes
**GET** `/api/admin/classes`

**Response:**
```json
[
  {
    "id": 1,
    "name": "Class 10",
    "description": "Tenth Standard"
  }
]
```

---

### 2.8 Get All Subjects
**GET** `/api/admin/subjects`

**Response:**
```json
[
  {
    "id": 1,
    "name": "Mathematics",
    "description": "Math Subject"
  }
]
```

---

## 3. TEACHER DASHBOARD ENDPOINTS

### 3.1 Get Teacher Dashboard
**GET** `/api/teacher/dashboard`

**Response:**
```json
{
  "teacherId": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "classes": [
    {
      "id": 1,
      "name": "Class 10"
    }
  ],
  "subjects": [
    {
      "id": 1,
      "name": "Mathematics"
    }
  ],
  "totalChapters": 5,
  "totalVideos": 10,
  "totalNotes": 8,
  "totalStudents": 50
}
```

---

## 4. TEACHER PROFILE ENDPOINTS

### 4.1 Select Classes
**POST** `/api/teacher/select-classes`

**Request Body:**
```json
{
  "classIds": [1, 2, 3]
}
```

**Response:**
```json
"Classes selected successfully"
```

---

### 4.2 Select Subjects
**POST** `/api/teacher/select-subjects`

**Request Body:**
```json
{
  "subjectIds": [1, 2]
}
```

**Response:**
```json
"Subjects selected successfully"
```

---

## 5. CHAPTER ENDPOINTS

### 5.1 Create Chapter
**POST** `/api/teacher/chapters`

**Request Body:**
```json
{
  "title": "Algebra Basics",
  "description": "Introduction to Algebra",
  "subjectId": 1
}
```

**Response:**
```json
"Chapter created successfully"
```

---

### 5.2 Get Chapters by Subject
**GET** `/api/teacher/chapters/subject/{subjectId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Algebra Basics",
    "description": "Introduction to Algebra",
    "subjectId": 1,
    "subjectName": "Mathematics"
  }
]
```

---

## 6. VIDEO ENDPOINTS

### 6.1 Upload Video
**POST** `/api/teacher/videos`

**Request Body:**
```json
{
  "title": "Introduction to Algebra",
  "description": "Basic concepts of algebra",
  "chapterId": 1,
  "contentType": "FREE",
  "price": 0,
  "duration": 1800
}
```

**Note:** `contentType` can be `FREE` or `PAID`. If `PAID`, `price` is required.

**Response:**
```json
"Video uploaded with id: 1"
```

---

### 6.2 Get Videos by Chapter
**GET** `/api/teacher/videos/chapter/{chapterId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Introduction to Algebra",
    "description": "Basic concepts of algebra",
    "videoUrl": "https://example.com/videos/123456",
    "thumbnailUrl": null,
    "duration": 1800,
    "contentType": "FREE",
    "price": 0,
    "chapterId": 1,
    "chapterName": "Algebra Basics",
    "createdAt": "2026-02-19T10:30:00"
  }
]
```

---

### 6.3 Get Videos by Teacher
**GET** `/api/teacher/videos/teacher/{teacherId}`

**Response:** Same as above

---

## 7. NOTES ENDPOINTS

### 7.1 Upload Note
**POST** `/api/teacher/notes`

**Request Body:**
```json
{
  "title": "Algebra Formulas PDF",
  "noteType": "PDF",
  "chapterId": 1,
  "contentType": "PAID",
  "price": 99.99
}
```

**Note:** `noteType` can be `PDF` or `PPT`. `contentType` can be `FREE` or `PAID`.

**Response:**
```json
"Note uploaded with id: 1"
```

---

### 7.2 Get Notes by Chapter
**GET** `/api/teacher/notes/chapter/{chapterId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Algebra Formulas PDF",
    "noteType": "PDF",
    "fileUrl": "https://example.com/notes/123456",
    "fileSize": 2048000,
    "contentType": "PAID",
    "price": 99.99,
    "chapterId": 1,
    "chapterName": "Algebra Basics",
    "createdAt": "2026-02-19T10:30:00"
  }
]
```

---

### 7.3 Get Notes by Teacher
**GET** `/api/teacher/notes/teacher/{teacherId}`

**Response:** Same as above

---

## 8. STUDENT GROUP ENDPOINTS

### 8.1 Create Group
**POST** `/api/teacher/groups`

**Request Body:**
```json
{
  "name": "Math Batch 2026",
  "description": "Mathematics batch for Class 10",
  "groupType": "BATCH",
  "classId": 1,
  "subjectId": 1,
  "studentIds": [1, 2, 3, 4, 5]
}
```

**Note:** `groupType` can be `BATCH` or `SUBJECT`. `subjectId` required only for `SUBJECT` type.

**Response:**
```json
"Group created with id: 1"
```

---

### 8.2 Get Groups by Teacher
**GET** `/api/teacher/groups/teacher/{teacherId}`

**Response:**
```json
[
  {
    "id": 1,
    "name": "Math Batch 2026",
    "description": "Mathematics batch for Class 10",
    "groupType": "BATCH",
    "classId": 1,
    "className": "Class 10",
    "subjectId": 1,
    "subjectName": "Mathematics",
    "students": [
      {
        "id": 1,
        "firstName": "Alice",
        "lastName": "Smith",
        "email": "alice@example.com"
      }
    ],
    "createdAt": "2026-02-19T10:30:00"
  }
]
```

---

### 8.3 Get Group by ID
**GET** `/api/teacher/groups/{groupId}`

**Response:** Same as above (single object)

---

## 9. ASSIGNMENT ENDPOINTS

### 9.1 Create Assignment
**POST** `/api/teacher/assignments`

**Request Body:**
```json
{
  "title": "Algebra Homework 1",
  "description": "Solve problems 1-10 from Chapter 1",
  "classId": 1,
  "subjectId": 1,
  "chapterId": 1,
  "totalMarks": 100,
  "passingMarks": 40,
  "dueDate": "2026-02-25"
}
```

**Response:**
```json
"Assignment created with id: 1"
```

---

### 9.2 Get Assignments by Chapter
**GET** `/api/teacher/assignments/chapter/{chapterId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Algebra Homework 1",
    "description": "Solve problems 1-10 from Chapter 1",
    "totalMarks": 100,
    "passingMarks": 40,
    "dueDate": "2026-02-25",
    "teacherId": 1
  }
]
```

---

## 10. ANNOUNCEMENT ENDPOINTS

### 10.1 Create Announcement (Group or Broadcast)
**POST** `/api/teacher/announcements`

**Request Body for Broadcast (All Students):**
```json
{
  "title": "Exam Schedule Update",
  "message": "Math exam has been postponed to March 1st",
  "isBroadcast": true
}
```

**Request Body for Group:**
```json
{
  "title": "Group Meeting",
  "message": "We will have a doubt clearing session tomorrow",
  "isBroadcast": false,
  "groupId": 1
}
```

**Response:**
```json
"Announcement created with id: 1"
```

---

### 10.2 Get Announcements by Teacher
**GET** `/api/teacher/announcements/teacher/{teacherId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Exam Schedule Update",
    "message": "Math exam has been postponed to March 1st",
    "teacherId": 1,
    "teacherName": "John Doe",
    "groupId": null,
    "groupName": null,
    "isBroadcast": true,
    "createdAt": "2026-02-19T10:30:00"
  }
]
```

---

### 10.3 Get Broadcast Announcements
**GET** `/api/teacher/announcements/broadcast`

**Response:** Same as above

---

### 10.4 Get Announcements by Group
**GET** `/api/teacher/announcements/group/{groupId}`

**Response:** Same as above

---

## 11. GROUP CHAT ENDPOINTS

### 11.1 Send Message (Teacher)
**POST** `/api/teacher/group-chat`

**Request Body:**
```json
{
  "groupId": 1,
  "message": "Hello everyone, today's class is at 5 PM"
}
```

**Response:**
```json
"Message sent with id: 1"
```

---

### 11.2 Get Chat Messages by Group
**GET** `/api/teacher/group-chat/{groupId}`

**Response:**
```json
[
  {
    "id": 1,
    "groupId": 1,
    "senderId": 1,
    "senderName": "John Doe",
    "senderType": "TEACHER",
    "message": "Hello everyone, today's class is at 5 PM",
    "sentAt": "2026-02-19T10:30:00"
  }
]
```

---

## 12. WATCH HISTORY & ENGAGEMENT ENDPOINTS

### 12.1 Get Watch History by Teacher
**GET** `/api/teacher/watch-history/teacher/{teacherId}`

**Response:**
```json
[
  {
    "id": 1,
    "studentId": 1,
    "studentName": "Alice Smith",
    "videoId": 1,
    "videoTitle": "Introduction to Algebra",
    "watchTime": 1500,
    "completionPercentage": 83,
    "watchedAt": "2026-02-19T10:30:00"
  }
]
```

---

### 12.2 Get Watch History by Student
**GET** `/api/teacher/watch-history/student/{studentId}`

**Response:** Same as above

---

## 13. EARNINGS ENDPOINTS

### 13.1 Get Earnings by Teacher
**GET** `/api/teacher/earnings/{teacherId}`

**Response:**
```json
[
  {
    "id": 1,
    "earningType": "VIDEO",
    "contentId": 1,
    "contentTitle": "Advanced Algebra",
    "amount": 199.99,
    "description": "Video purchase by student",
    "earnedAt": "2026-02-19T10:30:00"
  }
]
```

---

### 13.2 Get Total Earnings
**GET** `/api/teacher/earnings/{teacherId}/total`

**Response:**
```json
{
  "teacherId": 1,
  "totalEarnings": 5999.97
}
```

---

## 14. CURRICULUM ENDPOINTS

### 14.1 Create Curriculum
**POST** `/api/teacher/curriculum`

**Request Body:**
```json
{
  "title": "Algebra Curriculum",
  "description": "Complete algebra curriculum for Class 10",
  "chapterId": 1
}
```

**Response:**
```json
"Curriculum created id: 1"
```

---

### 14.2 Get Curriculum by Chapter
**GET** `/api/teacher/curriculum/chapter/{chapterId}`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Algebra Curriculum",
    "description": "Complete algebra curriculum for Class 10",
    "chapterId": 1,
    "teacherId": 1,
    "createdAt": "2026-02-19T10:30:00"
  }
]
```

---

## 15. CURRICULUM CHAT ENDPOINTS

### 15.1 Send Chat Message
**POST** `/api/teacher/curriculum/chat`

**Request Body:**
```json
{
  "curriculumId": 1,
  "message": "Great explanation!"
}
```

**Response:**
```json
"Message sent"
```

---

### 15.2 Get Chat by Curriculum
**GET** `/api/teacher/curriculum/chat/{curriculumId}`

**Response:**
```json
[
  {
    "id": 1,
    "curriculumId": 1,
    "senderId": 1,
    "senderRole": "TEACHER",
    "message": "Great explanation!",
    "sentAt": "2026-02-19T10:30:00"
  }
]
```

---

## ENUM VALUES

### ContentType
- `FREE`
- `PAID`

### NoteType
- `PDF`
- `PPT`

### GroupType
- `BATCH`
- `SUBJECT`

### EarningType
- `VIDEO`
- `NOTE`

### SenderType
- `TEACHER`
- `STUDENT`

### Role
- `ADMIN`
- `TEACHER`
- `USER`

### ApprovalStatus
- `PENDING`
- `APPROVED`
- `REJECTED`

---

## ERROR RESPONSES

All errors return appropriate HTTP status codes with message:

```json
{
  "message": "Error description here"
}
```

Common status codes:
- `400` - Bad Request
- `401` - Unauthorized (Invalid or missing token)
- `403` - Forbidden (Insufficient permissions)
- `404` - Not Found
- `500` - Internal Server Error

---

## SWAGGER UI

Access Swagger UI for interactive API documentation:
```
http://localhost:8080/swagger-ui.html
```

Click "Authorize" button and enter:
```
Bearer your_jwt_token_here
```

---

**Document Version:** 1.0  
**Last Updated:** February 19, 2026
