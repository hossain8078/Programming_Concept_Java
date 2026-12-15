package finalproject;
import java.io.ObjectOutputStream;

/**
 * Handles lookup (select) requests.
 * @author Alamgir
 */
public class SQLSelectService extends Service {

    public SQLSelectService(String command, ObjectOutputStream output)
    {
        super(command, output);
    }

    /**
     * Errors are thrown to ProcessSQL, which sends them to the client
     */
    @Override
    public void doWork() throws Exception
    {
        //split command into two parts (command and id)
        String[] commandArray = command.split("\\|", 2);
        int id = Integer.parseInt(commandArray[1]);

        Song s = new SongDAO().getSongById(id);
        if (s == null)
        {
            reply(Protocol.ERROR + "Invalid ID");
            return;
        }
        //convert song object into string response
        reply(s.getId() + "|" + Protocol.encode(s.getTitle()) + "|" + Protocol.encode(s.getArtist())
                + "|" + Protocol.encode(s.getAlbum()) + "|" + s.getReleaseYear() + "|" + s.getGenreId());
    }
}
