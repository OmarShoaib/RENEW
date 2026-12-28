package edu.aku.omarshoaib.renew.activity.sections;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.BaseActivity;
import edu.aku.omarshoaib.renew.databinding.ActivitySectionA2Binding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.model.Form1;

public class SectionA2 extends BaseActivity {

    private final Activity activity = SectionA2.this;
    ActivitySectionA2Binding bi;
    private Form1.SA2 data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_section_a2);

        data = Form1.SA2.getData();
        if (data == null) {
            data = new Form1.SA2();
        }
        bi.setForm(data);
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;
        Form1.SA2.saveData(data);
        AppConstants.gotoActivity(activity, SectionA3.class, true);
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }
}
