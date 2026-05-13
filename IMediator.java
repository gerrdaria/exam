public interface IMediator {

void chekMassage (String channel, String message);
void valid(String channel, String message);
void sendMessage(String channel, String message, IUser sender);

}