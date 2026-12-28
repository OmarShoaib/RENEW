package edu.aku.omarshoaib.renew.activity.sections;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.BaseActivity;
import edu.aku.omarshoaib.renew.databinding.ActivitySectionA3Binding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.model.Form1;

public class SectionA3 extends BaseActivity {

    private final Activity activity = SectionA3.this;
    ActivitySectionA3Binding bi;
    private Form1.SA3 data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_section_a3);

        data = Form1.SA3.getData();
        if (data == null) {
            data = new Form1.SA3();
        }
        bi.setForm(data);
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;
        Form1.SA3.saveData(data);
        AppConstants.gotoActivity(activity, SectionB1.class, true);
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }
}
