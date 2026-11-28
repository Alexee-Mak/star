package by.vsu;

import pckg.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

public class Storage {
    private static String jdbcUrl = null;
    private static String jdbcUser = null;
    private static String jdbcPassword = null;

    public static void init(String jdbcDriver, String jdbcUrl, String jdbcUser, String jdbcPassword)
            throws ClassNotFoundException {
        Class.forName(jdbcDriver);
        Storage.jdbcUrl = jdbcUrl;
        Storage.jdbcUser = jdbcUser;
        Storage.jdbcPassword = jdbcPassword;
    }

    private static Connection getConnection() throws SQLException {
        Connection c = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
        c.setAutoCommit(false);
        return c;
    }


    public static User readUserById(Integer id) throws SQLException {
        String sql = "SELECT `id`, `login`, `password`, `role` FROM `users` WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            r = s.executeQuery();
            User user = null;
            if (r.next()) {
                user = new User();
                user.setId(r.getInt("id"));
                user.setLogin(r.getString("login"));
                user.setPassword(r.getString("password"));
                user.setRole(r.getString("role"));
            }
            c.commit();

            return user;

        } catch(SQLException e) {
        try {
            c.rollback();
        } catch(NullPointerException | SQLException e1) {}
        throw e;
    } finally {
        try {
            r.close();
        } catch(NullPointerException | SQLException e) {}
        try {
            s.close();
        } catch(NullPointerException | SQLException e) {}
        try {
            c.close();
        } catch(NullPointerException | SQLException e) {}
    }
    }

    public static User findUserByLogin(String login) throws SQLException {
        String sql = "SELECT `id`, `login`, `password`, `role` FROM `users` WHERE `login` = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try  {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, login);
            r = s.executeQuery();
            User user = null;
                if (r.next()) {
                    user = new User();
                    user.setId(r.getInt("id"));
                    user.setLogin(r.getString("login"));
                    user.setPassword(r.getString("password"));
                    user.setRole(r.getString("role"));
                }
            c.commit();
            return user;

        } catch(SQLException e) {
            try {
                c.rollback();
            } catch(NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try {
                r.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                s.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                c.close();
            } catch(NullPointerException | SQLException e) {}
        }
    }

    public static void createUser(User user) throws SQLException {
        String sql = "INSERT INTO `users` (`login`, `password`, `role`) VALUES (?, ?, ?)";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, user.getLogin());
            s.setString(2, user.getPassword());
            s.setString(3, user.getRole());
            s.executeUpdate();
            c.commit();
        } catch(SQLException e) {
        try {
            c.rollback();
        } catch(NullPointerException | SQLException e1) {}
        throw e;

    } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static Collection<User> readAllUsers() throws SQLException {
        String sql = "SELECT `id`, `login`, `password`, `role` FROM `users`";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            Collection<User> users = new ArrayList<>();
            while (r.next()) {
                User user = new User();
                user.setId(r.getInt("id"));
                user.setLogin(r.getString("login"));
                user.setPassword(r.getString("password"));
                user.setRole(r.getString("role"));
                users.add(user);
            }
            c.commit();
            return users;

        } catch(SQLException e) {
            try {
                c.rollback();
            } catch(NullPointerException | SQLException e1) {}
            throw e;

        } finally {
            try {
                r.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                s.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                c.close();
            } catch(NullPointerException | SQLException e) {}
        }
    }

    public static void updateUser(User user) throws SQLException {
        String sql = "UPDATE `users` SET `login` = ?, `password` = ?, `role` = ? WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, user.getLogin());
            s.setString(2, user.getPassword());
            s.setString(3, user.getRole());
            s.setInt(4, user.getId());
            s.executeUpdate();
            c.commit();

        } catch(SQLException e) {
            try {
                c.rollback();
            } catch(NullPointerException | SQLException e1) {}
            throw e;

        } finally {
            try {
                s.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                c.close();
            } catch(NullPointerException | SQLException e) {}
        }
    }

    public static void deleteUser(Integer id) throws SQLException {
        String sql = "DELETE FROM `users` WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try  {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();
            c.commit();
        } catch(SQLException e) {
            try {
                c.rollback();
            } catch(NullPointerException | SQLException e1) {}
            throw e;

        } finally {
            try {
                s.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                c.close();
            } catch(NullPointerException | SQLException e) {}
        }
    }


    public static Collection<Project> readAllProjects() throws SQLException {
        String sql = "SELECT `id`, `name`, `customer`, `programmers_count`, `start_date`, `end_date` FROM `projects`";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            Collection<Project> projects = new ArrayList<>();
            while (r.next()) {
                Project project = new Project();
                project.setId(r.getInt("id"));
                project.setName(r.getString("name"));
                project.setCustomer(r.getString("customer"));
                project.setProgrammersCount(Storage.readProgrammersByProject(project.getId()).size());
                project.setStartDate(r.getDate("start_date").toLocalDate());
                project.setEndDate(r.getDate("end_date").toLocalDate());
                projects.add(project);
            }
            c.commit();
            return projects;
        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;
        } finally {
            try {
                r.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static Project readProjectById(Integer id) throws SQLException {
        String sql = "SELECT `id`, `name`, `customer`, `programmers_count`, `start_date`, `end_date` FROM `projects` WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            r = s.executeQuery();
            Project project = null;
            if (r.next()) {
                project = new Project();
                project.setId(r.getInt("id"));
                project.setName(r.getString("name"));
                project.setCustomer(r.getString("customer"));
                project.setProgrammersCount(r.getInt("programmers_count"));
                project.setStartDate(r.getDate("start_date").toLocalDate());
                project.setEndDate(r.getDate("end_date").toLocalDate());
            }
            c.commit();
            return project;

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                r.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static void createProject(Project project) throws SQLException {
        String sql = "INSERT INTO `projects` (`name`, `customer`, `start_date`, `end_date`) VALUES (?, ?, ?, ?)";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, project.getName());
            s.setString(2, project.getCustomer());
            s.setDate(3, Date.valueOf(project.getStartDate()));
            s.setDate(4, Date.valueOf(project.getEndDate()));
            s.executeUpdate();

            c.commit();

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static void updateProject(Project project) throws SQLException {
        String sql = "UPDATE `projects` SET `name` = ?, `customer` = ?, `start_date` = ?, `end_date` = ? WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, project.getName());
            s.setString(2, project.getCustomer());
            s.setDate(3, Date.valueOf(project.getStartDate()));
            s.setDate(4, Date.valueOf(project.getEndDate()));
            s.setInt(5, project.getId());
            s.executeUpdate();

            c.commit();

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static void deleteProject(Integer id) throws SQLException {
        String sql = "DELETE FROM `projects` WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();

            c.commit();

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }


    private static void updateProgrammersCount(Connection c, Integer projectId) throws SQLException {
        if (projectId == null) return;
        String sql = "UPDATE `projects` SET `programmers_count` = "
                + "(SELECT COUNT(*) FROM `programmers` WHERE `project_id` = ?) WHERE `id` = ?";
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, projectId);
            s.setInt(2, projectId);
            s.executeUpdate();
        }
    }

    public static Collection<Programmer> readAllProgrammers() throws SQLException {
        String sql = "SELECT p.*, pr.name as project_name FROM programmers p "
                + "LEFT JOIN projects pr ON p.project_id = pr.id";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            Collection<Programmer> programmers = new ArrayList<>();
            while (r.next())
                programmers.add(extractProgrammer(r));

            c.commit();
            return programmers;

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                r.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static Collection<Programmer> readProgrammersByProject(Integer projectId) throws SQLException {
        String sql = "SELECT p.*, pr.name as project_name FROM programmers p "
                + "LEFT JOIN projects pr ON p.project_id = pr.id "
                + "WHERE p.project_id = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, projectId);
            r = s.executeQuery();
            Collection<Programmer> programmers = new ArrayList<>();
            while (r.next())
                programmers.add(extractProgrammer(r));

            c.commit();
            return programmers;

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static Programmer readProgrammerById(Integer id) throws SQLException {
        String sql = "SELECT p.*, pr.name as project_name FROM programmers p "
                + "LEFT JOIN projects pr ON p.project_id = pr.id "
                + "WHERE p.id = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            r = s.executeQuery();
            Programmer p = null;
            if (r.next()) p = extractProgrammer(r);
            c.commit();
            return p;

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                r.close();
            } catch(NullPointerException | SQLException e) {}
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {}
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void createProgrammer(Programmer programmer) throws SQLException {
        String sql = "INSERT INTO `programmers` (`project_id`, `last_name`, `first_name`, `middle_name`, "
                + "`pr_role`, `start_date`, `end_date`, `money`, `full_time`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            setProgrammerParams(s, programmer);
            s.executeUpdate();
            if (programmer.getProjectId() != null)
                updateProgrammersCount(c, programmer.getProjectId());

            c.commit();
        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static void updateProgrammer(Programmer programmer) throws SQLException {
        //System.out.println("*****************************************************");
        Integer oldProjectId = null;
        if (programmer.getId() != null) {
            Programmer old = readProgrammerById(programmer.getId());
            if (old != null) oldProjectId = old.getProjectId();
        }

        String sql = "UPDATE `programmers` SET `project_id` = ?, `last_name` = ?, `first_name` = ?, "
                + "`middle_name` = ?, `pr_role` = ?, `start_date` = ?, `end_date` = ?, "
                + "`money` = ?, `full_time` = ? WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            setProgrammerParams(s, programmer);
            s.setInt(10, programmer.getId());
            s.executeUpdate();

            if (oldProjectId != null && !oldProjectId.equals(programmer.getProjectId()))
                updateProgrammersCount(c, oldProjectId);
            if (programmer.getProjectId() != null)
                updateProgrammersCount(c, programmer.getProjectId());

            c.commit();

        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }

    public static void deleteProgrammer(Integer id) throws SQLException {
        Integer projectId = null;
        Programmer p = readProgrammerById(id);
        if (p != null) projectId = p.getProjectId();

        String sql = "DELETE FROM `programmers` WHERE `id` = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();
            if (projectId != null)
                updateProgrammersCount(c, projectId);
            c.commit();

        } catch (
                SQLException e) {
            try {
                c.rollback();
            } catch (NullPointerException | SQLException e1) {
            }
            throw e;

        } finally {
            try {
                s.close();
            } catch (NullPointerException | SQLException e) {
            }
            try {
                c.close();
            } catch (NullPointerException | SQLException e) {
            }
        }
    }


    private static Programmer extractProgrammer(ResultSet r) throws SQLException {
        Programmer p = new Programmer();
        p.setId(r.getInt("id"));
        p.setProjectId(r.getObject("project_id") != null ? r.getInt("project_id") : null);
        p.setLastName(r.getString("last_name"));
        p.setFirstName(r.getString("first_name"));
        p.setMiddleName(r.getString("middle_name"));
        p.setPrRole(r.getString("pr_role"));
        p.setStartDate(r.getDate("start_date").toLocalDate());
        p.setEndDate(r.getDate("end_date").toLocalDate());
        p.setMoney(r.getDouble("money"));
        p.setFullTime(r.getBoolean("full_time"));
        p.setProjectName(r.getString("project_name"));
        return p;
    }

    private static void setProgrammerParams(PreparedStatement s, Programmer p) throws SQLException {
        if (p.getProjectId() != null) {
            s.setInt(1, p.getProjectId());
        } else
            s.setNull(1, Types.INTEGER);
        s.setString(2, p.getLastName());
        s.setString(3, p.getFirstName());
        s.setString(4, p.getMiddleName());
        s.setString(5, p.getPrRole());
        s.setDate(6, Date.valueOf(p.getStartDate()));
        s.setDate(7, Date.valueOf(p.getEndDate()));
        s.setDouble(8, p.getMoney());
        s.setBoolean(9, p.isFullTime());
    }
}