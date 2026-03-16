<!DOCTYPE html>
<html>
<head><title>Add Item</title></head>
<body>
    <h2>Add New Item</h2>
    <form action="items" method="post">
        <input type="hidden" name="action" value="create"/>
        Name: <input type="text" name="name"/>
        <input type="submit" value="Save"/>
    </form>
    <a href="items">Back to List</a>
</body>
</html>