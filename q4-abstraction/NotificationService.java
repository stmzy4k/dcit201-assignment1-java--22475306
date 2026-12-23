// Richmond Azuntaaba
// 22475306
// Question 4

import java.util.List;

public class NotificationService {
    public void dispatchAll(List<Notification> notification) {
        for (Notification n : notification) {
            n.send();
        }
    }

    public void scheduleAll(List<Schedulable> items, String dateTime) {
        for (Schedulable item : items) {
            item.schedule(dateTime);
        }
    }
}