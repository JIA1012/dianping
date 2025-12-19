// D:\study_java\java\hm-dianping\src\main\java\com\hmdp\utils\ILock.java
public interface ILock {
    /**
     * 尝试获取锁
     * @param timeoutSec 超时时间，单位秒
     * @return true 成功 false 失败
     */
    boolean tryLock(long timeoutSec);

    /**
     * 释放锁
     */
    void unlock();
}
