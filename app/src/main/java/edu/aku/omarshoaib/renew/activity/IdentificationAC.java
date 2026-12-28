package edu.aku.omarshoaib.renew.activity;

import static edu.aku.omarshoaib.renew.global.AppConstants._EMPTY_;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import java.util.Objects;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.sections.SectionA1;
import edu.aku.omarshoaib.renew.database.AppDatabase;
import edu.aku.omarshoaib.renew.databinding.ActivityIdentificationBinding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.global.MainApp;
import edu.aku.omarshoaib.renew.model.Form1;

public class IdentificationAC extends BaseActivity {

    private final String TAG = getClass().getSimpleName();
    private final Activity activity = IdentificationAC.this;

    ActivityIdentificationBinding bi;
    private AppDatabase appDatabase;

    private Form1.SF1 sF1;
    private Button posBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_identification);

        // Init toolbar
        AppConstants.initToolbar(activity, getString(R.string.identification), "", false);

        // Init form1 for the first time
        Form1.initMeta();
        sF1 = new Form1.SF1();
        sF1.setDist(MainApp.user.getDistId());
        bi.setForm(sF1);

        appDatabase = AppDatabase.getDBInstance();

        initUI();
    }

    private void initUI() {
        bi.a102.setEnabled(false);
        posBtn = bi.endButtonsLayout.findViewById(R.id.posBtn);
        posBtn.setEnabled(true);
        bi.a107.setMask("#.#");
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;

        // Do not allow synced form1 to be edited
        if (appDatabase.form1Dao().isFormSynced(MainApp.user.getDistId(), Objects.requireNonNull(bi.a107.getText()).toString()))
            MainApp.isSynced = true;

        String hhId = Objects.requireNonNull(bi.a107.getText()).toString();
        MainApp.form1.setDistrictCode(MainApp.user.getDistId());
        MainApp.form1.setScrId(hhId);
        Form1.saveMainData(hhId);
        Form1.SF1.saveData(sF1);
        AppConstants.gotoActivity(activity, SectionA1.class, true);
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        AppConstants.gotoActivity(activity, MainActivity.class, true);
    }
}
