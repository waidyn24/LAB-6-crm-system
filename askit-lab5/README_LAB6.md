
# Lab 6 – REST Controllers

Added REST API on top of Lab 5 project.

## Endpoints

### Application Requests
- GET /api/requests
- GET /api/requests/{id}
- POST /api/requests
- PUT /api/requests/{id}
- DELETE /api/requests/{id}

**POST /api/requests sample**
```json
{
  "userName": "Nurzhan",
  "courseId": 2,
  "commentary": "Interested in front-end course",
  "phone": "+77070000000",
  "handled": false
}
```

### Courses
- GET /api/courses
- POST /api/courses
- DELETE /api/courses/{id}

### Operators
- GET /api/operators
- POST /api/operators
- PUT /api/operators/{id}/assign/{requestId}

## Notes
- JSON in/out, using entities directly.
- Simple 404 handling with `NotFoundException` and `@ResponseStatus`.
