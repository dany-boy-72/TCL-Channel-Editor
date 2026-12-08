package uk.tclchannel.editor;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  try {
   Intent i = new Intent();
   i.setClassName("com.tcl.tv", "com.tcl.tv.channellist.ui.activity.ChannelManagerActivity");
   startActivity(i); finish();
  } catch (RuntimeException e) {
   new AlertDialog.Builder(this).setTitle("Cannot open TCL Channel Editor").setMessage("The TV did not allow the editor to open. Try switching to Live TV first.\n\n" + e.getClass().getSimpleName()).setPositiveButton("Close", (d,w)->finish()).setOnCancelListener(d->finish()).show();
  }
 }
}
