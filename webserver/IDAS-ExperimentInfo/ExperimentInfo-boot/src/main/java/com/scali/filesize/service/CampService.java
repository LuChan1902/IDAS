package com.scali.filesize.service;

import java.util.HashMap;
import java.util.List;

/**
 * @Author:HE
 * @Date:Created in 12:07 2024/1/4
 * @Description:
 */
public interface CampService {

    public List<List<String>> getCampPulseinfo();

    public List<List<String>> getCampIpinfo();

    public HashMap<String, Long> getSignalDashinfo();

}
