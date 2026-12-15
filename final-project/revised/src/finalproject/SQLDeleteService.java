package finalproject;
import java.io.ObjectOutputStream;

/**
 * Handles delete requests.
 * @author Alamgir
 */
public class SQLDeleteService extends Service {

    public SQLDeleteService(String command, ObjectOutputStream output)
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

        if (new SongDAO().deleteSongById(id) > 0)
        {
            reply("Song deleted successfully");
        }
        else
        {
            reply(Protocol.ERROR + "Song not found");
        }
    }
}
