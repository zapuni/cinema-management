<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Add Movie Information</title>
    <style>
        body { font-family: sans-serif; }
        .form-container { border: 1px solid black; padding: 20px; width: 500px; margin: 20px auto; }
        .form-title { text-align: center; }
        .form-table { width: 100%; }
        .form-table td { padding: 5px; }
        .form-table td:first-child { text-align: right; width: 100px; }
        input[type="text"], input[type="number"], select, textarea { width: 250px; padding: 5px; }
        .button-container { margin-top: 20px; display: flex; justify-content: space-between; }
        .btn { padding: 8px 15px; border: 1px solid black; text-decoration: none; color: black; }
        .btn-save { background-color: #90EE90; } /* LightGreen */
        .btn-return { background-color: #FFFFE0; } /* LightYellow */
        .poster-container { display: flex; align-items: center; }
        .poster-container input[type="text"] { flex-grow: 1; }
    </style>
</head>
<body>

<div class="form-container">
    <h2 class="form-title">Add Movie Information</h2>
    <h4>Add movie form</h4>

    <form method="post" action="${pageContext.request.contextPath}/movie">
        <table class="form-table">
            <tr>
                <td>Title:</td>
                <td><input type="text" name="title" required/></td>
            </tr>
            <tr>
                <td>Genre:</td>
                <td>
                    <select name="genre" required>
                        <option value="">-- Select Genre --</option>
                        <option value="Action">Action</option>
                        <option value="Adventure">Adventure</option>
                        <option value="Comedy">Comedy</option>
                        <option value="Drama">Drama</option>
                        <option value="Fantasy">Fantasy</option>
                        <option value="Horror">Horror</option>
                        <option value="Sci-Fi">Sci-Fi</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Duration:</td>
                <td><input type="number" name="duration" placeholder="in minutes" required/></td>
            </tr>
            <tr>
                <td>Rating:</td>
                <td>
                    <select name="rating" required>
                        <option value="">-- Select Rating --</option>
                        <option value="1">★</option>
                        <option value="2">★★</option>
                        <option value="3">★★★</option>
                        <option value="4">★★★★</option>
                        <option value="5">★★★★★</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Director:</td>
                <td><input type="text" name="director" required/></td>
            </tr>
            <tr>
                <td>Actors:</td>
                <td><input type="text" name="actors" /></td>
            </tr>
            <tr>
                <td>Release Date:</td>
                <td><input type="datetime-local" name="releaseDate" required/></td>
            </tr>
            <tr>
                <td>Age Limit:</td>
                <td>
                    <select name="ageLimit" required>
                        <option value="">-- Select Age Limit --</option>
                        <option value="P">P - General Audience</option>
                        <option value="13+">13+</option>
                        <option value="16+">16+</option>
                        <option value="18+">18+</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Poster URL:</td>
                <td><input type="text" name="poster" placeholder="http://example.com/poster.jpg" /></td>
            </tr>
            <tr>
                <td>Status:</td>
                <td>
                    <select name="status" required>
                        <option value="">-- Select Status --</option>
                        <option value="Now Showing">Now Showing</option>
                        <option value="Coming Soon">Coming Soon</option>
                        <option value="Ended">Ended</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Description:</td>
                <td><textarea name="description" rows="3"></textarea></td>
            </tr>
        </table>

        <div class="button-container">
             <a href="${pageContext.request.contextPath}/movie" class="btn btn-return">Return</a>
             <button type="submit" class="btn btn-save">Save</button>
        </div>
    </form>
</div>

</body>
</html>