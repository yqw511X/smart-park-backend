package com.ruoyi.smartpart.utils;


import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.ruoyi.smartpart.service.TenantApplicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PayUtil {

    private static final Logger log = LoggerFactory.getLogger(PayUtil.class);

    @Value("${alipay.app-id}")
    private String APP_ID;

    @Value("${alipay.app-private-key}")
    private String APP_PRIVATE_KEY;

    @Value("${alipay.alipay-public-key}")
    private String ALIPAY_PUBLIC_KEY;

    @Value("${alipay.gateway-url}")
    private String GATEWAY_URL;

    @Value("${alipay.notify-url}")
    private String NOTIFY_URL;

    @Value("${alipay.return-url}")
    private String RETURN_URL;

    @Value("${alipay.charset}")
    private String CHARSET = "UTF-8";

    @Value("${alipay.format}")
    private String FORMAT = "JSON";

    @Value("${alipay.sign-type}")
    private String SIGN_TYPE = "RSA2";

    // 可以将 AlipayClient 设为单例，避免每次请求都创建新实例
    private AlipayClient alipayClient;

    public PayUtil() {
        // 初始化客户端，放在构造函数或初始化方法中
        this.alipayClient = new DefaultAlipayClient(GATEWAY_URL, APP_ID, APP_PRIVATE_KEY, FORMAT, CHARSET, ALIPAY_PUBLIC_KEY, SIGN_TYPE);
    }

    // 支付宝官方提供的接口
    public String sendRequestToAlipay(String outTradeNo, Double totalAmount, String subject) throws AlipayApiException {
        // 设置请求参数
        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        alipayRequest.setReturnUrl(RETURN_URL);
        alipayRequest.setNotifyUrl(NOTIFY_URL);

        // 使用 JSONObject 安全地构建业务参数
        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", outTradeNo); // 修正字段名
        bizContent.put("total_amount", totalAmount);
        bizContent.put("subject", subject);
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");

        alipayRequest.setBizContent(bizContent.toJSONString());

        // 请求
        String result = alipayClient.pageExecute(alipayRequest).getBody();
        log.info("支付宝支付请求返回结果: {}", result);
        return result;
    }

    // 通过订单编号查询
    public String query(String outTradeNo) {
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", outTradeNo);
        request.setBizContent(bizContent.toString());

        AlipayTradeQueryResponse response = null;
        String body = null;
        try {
            response = alipayClient.execute(request);
            body = response.getBody();
        } catch (AlipayApiException e) {
            log.error("查询支付宝订单状态失败: {}", e.getMessage(), e);
        }
        if (response != null && response.isSuccess()) {
            log.info("支付宝订单查询成功");
        } else {
            log.warn("支付宝订单查询失败或返回结果不包含成功标识");
        }
        return body;
    }
}