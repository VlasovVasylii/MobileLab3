package omgtu.ru;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LinearChatFragment extends Fragment {

    private int messageCount = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_linear_chat, container, false);

        LinearLayout messagesContainer = view.findViewById(R.id.messages_container);
        EditText editMessage = view.findViewById(R.id.edit_message);
        Button btnSend = view.findViewById(R.id.btn_send);
        ScrollView scrollView = view.findViewById(R.id.scroll_view);

        btnSend.setOnClickListener(v -> {
            String text = editMessage.getText().toString();
            if (text.isEmpty()) {
                text = "Message " + (++messageCount);
            }
            
            TextView textView = new TextView(getContext());
            textView.setText(text);
            textView.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            textView.setPadding(0, 8, 0, 8);
            
            messagesContainer.addView(textView);
            editMessage.setText("");

            // Scroll to bottom
            scrollView.post(() -> scrollView.fullScroll(View.FOCUS_DOWN));
        });

        return view;
    }
}