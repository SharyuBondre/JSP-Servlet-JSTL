<!DOCTYPE html>
<html>
<head><title>Edit Item</title></head>
<body>
    <h2>Edit Item</h2>
    <form action="items" method="post">
        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="${item.id}"/>
        Name: <input type="text" name="name" value="${item.name}"/>
        <input type="submit" value="Update"/>
    </form>
    <a href="items">Back to List</a>
</body>
</html>