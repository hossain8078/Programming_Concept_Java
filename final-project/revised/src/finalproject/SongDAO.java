package finalproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Handles all database operations.
 * Every value goes in through a ? in a PreparedStatement, so a title like
 * Don't Stop works and nobody can change the SQL by typing in a text box.
 * try (...) closes the connection by itself, also when there is an error.
 * @author Alamgir
 */
public class SongDAO {

    /**
     * Connects to the Songs database.
     * The login is not in the code. It is read from environment variables:
     * SONGS_DB_USER, SONGS_DB_PASSWORD and, only if the server is different, SONGS_DB_URL
     * @return the open connection
     * @throws SQLException if the login is missing or the database can not be reached
     */
    public Connection getConnection() throws SQLException
    {
        String url = System.getenv("SONGS_DB_URL");
        if (url == null)
        {
            url = "jdbc:sqlserver://localhost:1434;databaseName=Songs;trustServerCertificate=true";
        }
        String user = System.getenv("SONGS_DB_USER");
        String password = System.getenv("SONGS_DB_PASSWORD");
        if (user == null || password == null)
        {
            throw new SQLException("Set SONGS_DB_USER and SONGS_DB_PASSWORD first");
        }
        return DriverManager.getConnection(url, user, password);
    }

    /**
     * @return all songs in the database
     */
    public ArrayList<Song> getSongs() throws SQLException
    {
        ArrayList<Song> songs = new ArrayList<>();
        String query = "SELECT id, title, artist, releaseYear, genreId, album FROM Songs";
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(query);
                ResultSet rs = stmt.executeQuery())
        {
            while (rs.next())
            {
                songs.add(readSong(rs));
            }
        }
        return songs;
    }

    /**
     * @param id the song to find
     * @return the song, or null if there is no song with this ID
     */
    public Song getSongById(int id) throws SQLException
    {
        String query = "SELECT id, title, artist, releaseYear, genreId, album FROM Songs WHERE id = ?";
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(query))
        {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return readSong(rs);
                }
            }
        }
        return null;
    }

    /**
     * Adds a new song. The ID is created by the database.
     * @param s the song to add
     * @return number of rows added
     */
    public int insertSong(Song s) throws SQLException
    {
        String insert = "INSERT INTO Songs(title, artist, album, releaseYear, genreId) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(insert))
        {
            stmt.setString(1, s.getTitle());
            stmt.setString(2, s.getArtist());
            stmt.setString(3, s.getAlbum());
            stmt.setInt(4, s.getReleaseYear());
            stmt.setInt(5, s.getGenreId());
            return stmt.executeUpdate();
        }
    }

    /**
     * Updates all columns of the song with this ID.
     * @param s the song with the new values
     * @return number of rows changed, 0 if the ID does not exist
     */
    public int updateSongById(Song s) throws SQLException
    {
        String update = "UPDATE Songs SET title = ?, artist = ?, album = ?, releaseYear = ?, genreId = ? WHERE id = ?";
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(update))
        {
            stmt.setString(1, s.getTitle());
            stmt.setString(2, s.getArtist());
            stmt.setString(3, s.getAlbum());
            stmt.setInt(4, s.getReleaseYear());
            stmt.setInt(5, s.getGenreId());
            stmt.setInt(6, s.getId());
            return stmt.executeUpdate();
        }
    }

    /**
     * Deletes one song.
     * @param id the song to delete
     * @return number of rows deleted, 0 if the ID does not exist
     */
    public int deleteSongById(int id) throws SQLException
    {
        try (Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement("DELETE FROM Songs WHERE id = ?"))
        {
            stmt.setInt(1, id);
            return stmt.executeUpdate();
        }
    }

    /**
     * Makes a Song from the row the ResultSet is on now.
     */
    private Song readSong(ResultSet rs) throws SQLException
    {
        return new Song(rs.getInt(1), rs.getString(2), rs.getString(3),
                rs.getString(6), rs.getInt(4), rs.getInt(5));
    }
}
