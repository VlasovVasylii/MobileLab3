package omgtu.ru;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class NavigationFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_navigation, container, false);

        view.findViewById(R.id.btn_linear).setOnClickListener(v -> replaceFragment(new LinearChatFragment()));
        view.findViewById(R.id.btn_constraint).setOnClickListener(v -> replaceFragment(new ConstraintChatFragment()));
        view.findViewById(R.id.btn_frame).setOnClickListener(v -> replaceFragment(new FrameViewerFragment()));
        view.findViewById(R.id.btn_grid).setOnClickListener(v -> replaceFragment(new GridExampleFragment()));

        return view;
    }

    private void replaceFragment(Fragment fragment) {
        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}