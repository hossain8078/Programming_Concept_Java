package finalproject;
import java.io.ObjectOutputStream;

/**
 * Handles insert requests.
 * @author Alamgir
 */
public class SQLInsertService extends Service {

    public SQLInsertService(String command, ObjectOutputStream output)
    {
        super(command, output);
    }

    /**
     * Errors are thrown to ProcessSQL, which sends them to the client
     */
    @Override
    public void doWork() throws Exception
    {
        //split command into 6 parts, part 0 is the command itself
        String[] commandArray = command.split("\\|", 6);
        Song s = new Song(Protocol.decode(commandArray[1]), Protocol.decode(commandArray[2]),
                Protocol.decode(commandArray[3]), Integer.parseInt(commandArray[4]), Integer.parseInt(commandArray[5]));

        new SongDAO().insertSong(s);
        //if the SQL failed, insertSong throws an exception and this line does not run
        reply("Song inserted successfully");
    }
}
