package org.agentelf.yaml;

import lombok.Getter;
import org.agentelf.llm.LLMModelType;
import org.agentelf.task.task.ActionWrapper;
import org.agentelf.task.task.ActionWrapperBean;
import org.agentelf.task.task.Task;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.stereotype.Component;

@Component
public class TaskAndActionFactorySpring implements TaskAndActionFactory  {

    @Getter
    private final BeanFactory beanFactory;

    public TaskAndActionFactorySpring(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }

    @Override
    public Task createTask(String name) {
        return new Task();
    }

    @Override
    public ActionWrapper createAction(String name) {
        return new ActionWrapperBean(beanFactory.getBean(name));
    }

    @Override
    public LLMModelType getLLMModelType(String name) {
        return beanFactory.getBean(name, LLMModelType.class);
    }


}
