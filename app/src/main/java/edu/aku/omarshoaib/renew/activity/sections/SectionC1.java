package edu.aku.omarshoaib.renew.activity.sections;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.BaseActivity;
import edu.aku.omarshoaib.renew.databinding.ActivitySectionC1Binding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.model.Form1;

public class SectionC1 extends BaseActivity {

    private final Activity activity = SectionC1.this;
    ActivitySectionC1Binding bi;
    private Form1.SC data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_section_c1);

        data = Form1.SC.getData();
        if (data == null) {
            data = new Form1.SC();
        }
        bi.setForm(data);
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;
        Form1.SC.saveData(data);
        AppConstants.gotoActivity(activity, SectionD1.class, true);
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }
}
