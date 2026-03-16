<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Items List</title>
</head>
<body>
    <h2>Available Items</h2>
    <ul>
        <c:forEach var="item" items="${itemList}">
            <li><c:out value="${item}" /></li>
        </c:forEach>
    </ul>
</body>

</html>