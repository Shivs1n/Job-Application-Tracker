<h1 align="center">🚀 Job Application Tracker</h1>

<p align="center">
Backend application built using <b>Java, Spring Boot, and MySQL</b> to manage and track job applications efficiently.
</p>

<p align="center">
<b>Developer:</b> Shivukumar Kakhandaki <br>
<b>Email:</b> shivukumarkakhandaki181@gmail.com <br>
<b>Track:</b> Java API Development <br>
<b>College:</b> REVA University
</p>

<hr>

<h2>📌 Project Overview</h2>

<p>
The <b>Job Application Tracker</b> is a backend system designed to help job seekers manage multiple job applications efficiently.
Users can store company details, track the status of applications, manage follow-up reminders, and keep notes related to each application.
</p>

<p>
This project demonstrates backend development using <b>Spring Boot REST APIs, database integration, and layered architecture</b>.
</p>

<hr>

<h2>⚙️ Tech Stack</h2>

<table>
<tr>
<td><b>Language</b></td>
<td>Java</td>
</tr>

<tr>
<td><b>Framework</b></td>
<td>Spring Boot</td>
</tr>

<tr>
<td><b>Persistence</b></td>
<td>Spring Data JPA / Hibernate</td>
</tr>

<tr>
<td><b>Database</b></td>
<td>MySQL</td>
</tr>

<tr>
<td><b>Connector</b></td>
<td>MySQL Connector</td>
</tr>

<tr>
<td><b>Email Integration</b></td>
<td>Java Mail API</td>
</tr>
</table>

<hr>

<h2>✨ Features</h2>

<ul>
<li>Add new job applications</li>
<li>View all saved job applications</li>
<li>Update application status</li>
<li>Delete job entries</li>
<li>Track applied date and follow-up date</li>
<li>Store company links and notes</li>
<li>Automatic creation and update timestamps</li>
<li>Email configuration support for notifications</li>
</ul>

<hr>

<h2>🏗️ Project Architecture</h2>

<p>The project follows a layered backend architecture:</p>

<ul>
<li><b>Controller Layer</b> → Handles REST API requests</li>
<li><b>Service Layer</b> → Business logic implementation</li>
<li><b>Repository Layer</b> → Database operations using JPA</li>
<li><b>Entity Layer</b> → Database table mapping</li>
</ul>

<hr>

<h2>🗄️ Database Structure</h2>

<table>
<tr>
<th>Field</th>
<th>Description</th>
</tr>

<tr>
<td>id</td>
<td>Primary Key</td>
</tr>

<tr>
<td>companyName</td>
<td>Company name</td>
</tr>

<tr>
<td>designation</td>
<td>Job role applied for</td>
</tr>

<tr>
<td>companyLocation</td>
<td>Company location</td>
</tr>

<tr>
<td>companyLink</td>
<td>Link to job posting</td>
</tr>

<tr>
<td>applicationStatus</td>
<td>Status of job application</td>
</tr>

<tr>
<td>notes</td>
<td>Additional notes</td>
</tr>

<tr>
<td>appliedDate</td>
<td>Date of application</td>
</tr>

<tr>
<td>followUpDate</td>
<td>Follow-up reminder date</td>
</tr>

<tr>
<td>createdAt</td>
<td>Record creation timestamp</td>
</tr>

<tr>
<td>updatedAt</td>
<td>Last update timestamp</td>
</tr>

</table>

<hr>

<h2>🔗 REST API Endpoints</h2>

<h3>Add Job Application</h3>

<pre>
POST /addJob
</pre>

Example Request:

<pre>
{
 "companyName": "Deloitte",
 "designation": "Software Engineer",
 "companyLocation": "Bangalore",
 "companyLink": "https://company.com/job",
 "applicationStatus": "APPLIED",
 "notes": "Applied via referral",
 "appliedDate": "2026-03-13",
 "followUpDate": "2026-03-20"
}
</pre>

<h3>Get All Jobs</h3>

<pre>
GET /getJobDetails
</pre>

<h3>Update Application Status</h3>

<pre>
PUT /job/{id}?status=INTERVIEW
</pre>

<h3>Delete Job Application</h3>

<pre>
DELETE /jobId/{id}
</pre>

<hr>

<h2>▶️ How to Run the Project</h2>

<h3>1. Clone Repository</h3>

<pre>
git clone https://github.com/Shivs1n/Job-Application-Tracker.git
</pre>

<h3>2. Create Database</h3>

<pre>
CREATE DATABASE jobtrackerapplication;
</pre>

<h3>3. Configure application.properties</h3>

<pre>
spring.datasource.url=jdbc:mysql://localhost:3306/jobtrackerapplication
spring.datasource.username=your_username
spring.datasource.password=your_password
</pre>

<h3>4. Configure Email Environment Variables</h3>

<pre>
EMAIL_USERNAME=your_email
EMAIL_PASSWORD=your_app_password
</pre>

<h3>5. Run the Application</h3>

Run the Spring Boot application from your IDE.

<hr>

<h2>🚀 Future Improvements</h2>

<ul>
<li>Frontend dashboard</li>
<li>User authentication</li>
<li>Email follow-up reminders</li>
<li>Job analytics dashboard</li>
<li>Integration with job portals</li>
</ul>

<hr>

<h2>📚 Learning Outcomes</h2>

<ul>
<li>Building REST APIs using Spring Boot</li>
<li>Database persistence using JPA/Hibernate</li>
<li>Designing layered backend architecture</li>
<li>Handling timestamps with Hibernate</li>
<li>Integrating email services</li>
</ul>

<hr>

<p align="center">
⭐ If you find this project useful, consider giving the repository a star.
</p>
