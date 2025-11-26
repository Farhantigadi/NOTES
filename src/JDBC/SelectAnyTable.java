package JDBC;



import java.sql.*;

public class SelectAnyTable {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Demo",
                "root",
                "8858"
        );

        String sql = "SELECT * FROM customers";  // ANY table works

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        while (rs.next()) {
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rs.getString(i) + " | ");
            }
            System.out.println();
        }

        rs.close();
        ps.close();
        con.close();
    }
}


class InsertDemo {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Demo",
                "root",
                "8858"
        );

        String sql = "INSERT INTO customers(name, age) VALUES (?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "Farhan");
        ps.setInt(2, 23);

        int rows = ps.executeUpdate();
        System.out.println("Inserted: " + rows);

        ps.close();
        con.close();
    }
}


class UpdateDemo {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Demo",
                "root",
                "8858"
        );

        String sql = "UPDATE customers SET age = ? WHERE name = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, 30);
        ps.setString(2, "Farhan");

        int rows = ps.executeUpdate();
        System.out.println("Updated: " + rows);

        ps.close();
        con.close();
    }
}



class DeleteDemo {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Demo",
                "root",
                "8858"
        );

        String sql = "DELETE FROM customers WHERE name = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "Farhan");

        int rows = ps.executeUpdate();
        System.out.println("Deleted: " + rows);

        ps.close();
        con.close();
    }
}
//
//
//✅ 1. What is JDBC?
//
//        JDBC (Java Database Connectivity) is a Java API used to connect Java applications to databases and run SQL queries.
//
//        Interview explanation:
//
//        It lets Java talk to databases. Everything you do — insert, update, fetch, delete — is done through JDBC classes.
//
//        Possible interview questions:
//
//        What is JDBC and why is it used?
//
//        Explain the steps in JDBC.
//
//        What is DriverManager?
//
//        What is Connection?
//
//        Difference between Statement and PreparedStatement.
//
//        ✅ 2. What is Connection in JDBC?
//
//        It represents a session between Java and the database.
//
//        Interview explanation:
//
//        Whenever Java wants to perform any SQL operations, it must first connect to DB. That connection object is like a communication highway.
//
//        Interview questions:
//
//        What is the role of the Connection interface?
//
//        What happens if you don’t close the connection?
//
//        How can you improve performance? (Answer: connection pooling)
//
//        ✅ 3. What is Statement?
//
//        A Statement is used to run static SQL queries (queries with no inputs).
//
//        Interview explanation:
//
//        Statement is simple but unsafe. It executes SQL as plain text.
//
//        Interview questions:
//
//        When do you use Statement?
//
//        Why is Statement not secure?
//
//        Why is Statement slow compared to PreparedStatement?
//
//        ✅ 4. What is PreparedStatement?
//
//        PreparedStatement is used to execute dynamic queries with parameters (?).
//        It is faster, safer, and prevents SQL Injection.
//
//        Interview explanation:
//
//        PreparedStatement pre-compiles the SQL query. When you pass values, it treats them as data, not SQL commands.
//
//        Interview questions:
//
//        What is PreparedStatement?
//
//        Why is PreparedStatement faster?
//
//        How does PreparedStatement prevent SQL injection?
//
//        Can PreparedStatement execute batch operations?
//
//        ✅ 5. What is SQL Injection?
//
//        SQL Injection is an attack where a user inserts malicious SQL into your query.
//
//        Example:
//
//        User enters input:
//
//        ' OR '1'='1
//
//
//        If your code directly adds this into SQL query, the attacker can bypass login, delete data, etc.
//
//        Interview explanation:
//
//        SQL injection happens when user input is treated as SQL code. PreparedStatement fixes this.
//
//        Interview questions:
//
//        What is SQL injection?
//
//        How do you prevent SQL injection?
//
//        Why is PreparedStatement safe?
//
//        ✅ 6. What is ResultSet?
//
//        An object that holds the result of a SELECT query.
//
//        Interview explanation:
//
//        ResultSet is like a table in Java memory.
//        You move row by row using next() and read using getters (getString, getInt, etc).
//
//        Interview questions:
//
//        What is ResultSet?
//
//        How do you iterate through ResultSet?
//
//        What are ResultSet types (TYPE_FORWARD_ONLY, SCROLL_INSENSITIVE)?
//
//        ✅ 7. Why do we use PreparedStatement when table structure changes?
//
//        If you insert/select from different tables with different columns, you do NOT change your Java code logic — only the SQL inside PreparedStatement changes.
//
//        Interview explanation:
//
//        PreparedStatement adapts easily to different queries; you just update the SQL and parameters.
//
//        Interview questions:
//
//        Can we use PreparedStatement for different table structures?
//
//        Why is PreparedStatement flexible?
//
//        ✅ 8. CRUD Operations (Concept Only — No Code)
//
//        INSERT – Add new data
//
//        SELECT – Read data
//
//        UPDATE – Modify existing data
//
//        DELETE – Remove data
//
//        You perform all of them using PreparedStatement in real projects.
//
//        Interview questions:
//
//        Can you explain CRUD operations?
//
//        How do you insert/update/delete data in JDBC?
//
//        Difference between executeQuery() and executeUpdate()?


//✅ INDEXING (Simple Explanation)
//
//        Indexing in SQL is like a book index.
//
//        Instead of searching the whole book/page-by-page, the index helps the database find data faster.
//
//        Why indexing is used?
//
//        ✔ To speed up SELECT queries
//        ✔ To avoid scanning every row (full table scan)
//        ✔ To improve search, filtering, sorting, and joins
//
//        What indexing actually does?
//
//        When you create an index on a column:
//
//        CREATE INDEX idx_salary ON employees(salary);
//
//
//        The database creates a separate structure (usually B-Tree) where values of salary are stored in sorted form with pointers to actual rows.
//
//        So instead of scanning thousands of rows, the database directly jumps to the correct row using this tree.
//
//        What indexing does NOT do?
//
//        ✘ It does not store full table
//        ✘ It does not speed up INSERT/UPDATE/DELETE (they become slightly slower)
//        ✘ It does not reduce storage (it increases storage)
//
//        When NOT to use indexes?
//
//        Avoid indexing on:
//        ✘ Columns with too many duplicate values (e.g., gender, status)
//        ✘ Very small tables
//        ✘ Columns that change too frequently
//
//        ⭐ Most Asked Interview Questions on Indexing
//        1. What is an Index?
//
//        A data structure that speeds up data retrieval by avoiding full table scans.
//
//        2. Why do we use Indexes?
//
//        To improve SELECT query speed.
//
//        3. What type of index is commonly used?
//
//        B-Tree Index.
//
//        4. What are the disadvantages of Indexes?
//
//        They consume extra memory
//
//        Insert/Update/Delete become slower
//        Because each change must also update the index.
//
//        5. When should you create Indexes?
//
//        On columns used in WHERE
//
//        On columns used in JOIN
//
//        On high-cardinality columns (many unique values)
//
//        6. What is a Composite Index?
//
//        Index on more than one column.
//
//        Example:
//
//        CREATE INDEX idx_name_salary ON employees(name, salary);
//
//        7. What is the difference between clustered & non-clustered index?
//
//        ✔ Clustered Index: Sorts and stores the actual table data (only ONE per table).
//        ✔ Non-Clustered Index: Separate structure pointing to the data (multiple allowed).
//
//        ✅ ACID Properties (Simple Explanation)
//
//        ACID ensures that database transactions are safe, reliable, and consistent.
//
//        Let’s break them down simply.
//
//        🟦 A – Atomicity
//
//        “All or nothing.”
//
//        Either the entire transaction happens, or nothing happens.
//
//        Example:
//        If you transfer ₹500 from Account A to B:
//
//        Amount must be deducted from A
//
//        And credited to B
//
//        If one fails → whole transaction rolls back.
//
//        Interview Qs:
//
//        What is Atomicity?
//
//        How does rollback relate to Atomicity?
//
//        🟧 C – Consistency
//
//        Database moves from one valid state to another valid state.
//
//        Meaning:
//        Rules, constraints, data types should not be violated.
//
//        Example:
//        If age column accepts only numbers, a string like "abc" should never be saved.
//
//        Interview Qs:
//
//        What is consistency?
//
//        Can you give an example?
//
//        🟩 I – Isolation
//
//        Multiple transactions do not affect each other.
//
//        Each transaction behaves like it’s running alone.
//
//        Example:
//        Two people withdrawing money at the same time → both operations should not corrupt balance.
//
//        Interview Qs:
//
//        What is Isolation?
//
//        What are different isolation levels? (Read Uncommitted, Read Committed, Repeatable Read, Serializable)
//
//        🟥 D – Durability
//
//        Once a transaction is committed → it will permanently stay in the database.
//        Even if the system crashes or power goes out.
//
//        Example:
//        If money is transferred and committed, it will not disappear.
//
//        Interview Qs:
//
//        What is durability?
//
//        When is data considered durable?
