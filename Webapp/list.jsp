<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Items List</title></head>
<body>
    <h2>Items</h2>
    <a href="items?action=new">Add New Item</a>
    <table border="1">
        <tr><th>ID</th><th>Name</th><th>Actions</th></tr>
        <c:forEach var="item" items="${items}">
            <tr>
                <td>${item.id}</td>
                <td>${item.name}</td>
                <td>
                    <a href="items?action=edit&id=${item.id}">Edit</a>
                    <a href="items?action=delete&id=${item.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>