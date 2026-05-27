package com.zn.ai.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CalculatorTools {

    /**
     * Tool注解有两个可选字段:
     * name:工具名称,如果未提供该字段，方法名会作为工具的名称。
     * value:工具的描述信息
     * 根据工具的不同,即使没有任何描述，大语言模型可能也能更好的理解它,但通常提供清晰且有意义的名称和描述。
     * 这样LLM就能获取更多信息，以决定是否调用给定的工具以及如何调用
     *
     * @param a 数字1
     * @param b 数字2
     * @return 和
     */
    @Tool(name = "数学加法运算", value = "将两个数字相加,返回运算结果")
    public BigDecimal sum(
            @ToolMemoryId Long memoryId,
            @P(value = "数字1", required = true) BigDecimal a,
            @P(value = "数字2", required = true) BigDecimal b) {
        System.out.println("调用加法运算");
        return a.add(b);
    }

    @Tool(name = "数学减法运算", value = "将两个数字相减,返回运算结果")
    public BigDecimal subtract(BigDecimal a, BigDecimal b) {
        System.out.println("调用减法运算");
        return a.subtract(b);
    }

}
