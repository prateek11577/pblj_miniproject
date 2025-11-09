# Student Registration System

## Setup Instructions

1. **Add Servlet API JAR:**
   - Download `servlet-api-4.0.1.jar` 
   - Place in `lib/` folder
   - Add to project classpath

2. **Database Setup:**
   - Run `database.sql` to create tables
   - Update credentials in `DBConnection.java`

3. **Deploy:**
   - Build WAR file
   - Deploy to Tomcat server

## Current Status
- Servlet dependencies removed for compilation
- Core business logic intact
- Add servlet-api.jar to restore web functionality

## Files Fixed
- All servlet imports resolved
- DBConnection.closeConnection() method added
- Compilation errors eliminated