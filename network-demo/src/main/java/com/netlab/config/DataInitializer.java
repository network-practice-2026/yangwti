package com.netlab.config;

import com.netlab.model.KnowledgePoint;
import com.netlab.repository.KnowledgePointRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final KnowledgePointRepository repository;

    public DataInitializer(KnowledgePointRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return; // 已有数据则跳过

        // ── 应用层 (application) ──
        repository.save(new KnowledgePoint("application",
                "HTTP 协议", "超文本传输协议（HyperText Transfer Protocol），是 Web 浏览器与服务器之间的应用层通信协议。HTTP 基于请求-响应模型，默认使用 80 端口，HTTPS 使用 443 端口加密传输。", "协议"));
        repository.save(new KnowledgePoint("application",
                "DNS 系统", "域名系统（Domain Name System），将人类可读的域名（如 www.example.com）解析为机器可路由的 IP 地址。DNS 采用分层命名结构，包括根域名服务器、顶级域服务器和权威域名服务器。", "协议"));
        repository.save(new KnowledgePoint("application",
                "SMTP 协议", "简单邮件传输协议（Simple Mail Transfer Protocol），用于从客户端向邮件服务器发送邮件，以及在邮件服务器之间中继邮件。通常与 POP3 或 IMAP 配合使用完成邮件的收发。", "协议"));
        repository.save(new KnowledgePoint("application",
                "FTP 协议", "文件传输协议（File Transfer Protocol），用于在客户端与服务器之间传输文件。FTP 使用两个端口：20（数据）和 21（控制），支持主动模式和被动模式两种连接方式。", "协议"));

        // ── 传输层 (transport) ──
        repository.save(new KnowledgePoint("transport",
                "TCP 协议", "传输控制协议（Transmission Control Protocol），提供可靠的、面向连接的字节流传输服务。通过三次握手建立连接、四次挥手释放连接，使用序列号和确认机制保证数据的可靠传输。", "协议"));
        repository.save(new KnowledgePoint("transport",
                "UDP 协议", "用户数据报协议（User Datagram Protocol），提供无连接的、不可靠的数据报传输服务。UDP 开销小、延迟低，适用于视频流、VoIP、DNS 查询等对实时性要求高的场景。", "协议"));
        repository.save(new KnowledgePoint("transport",
                "端口号", "16 位整数（0~65535），用于标识传输层之上的应用层进程。0~1023 为知名端口（Well-Known Ports），如 HTTP=80、HTTPS=443、DNS=53；1024~49151 为注册端口；49152~65535 为动态/私有端口。", "概念"));
        repository.save(new KnowledgePoint("transport",
                "流量控制与拥塞控制", "TCP 使用滑动窗口机制进行流量控制（防止发送方淹没接收方），同时使用慢启动、拥塞避免、快速重传和快速恢复等算法进行拥塞控制（防止网络过载）。", "功能"));

        // ── 网络层 (network) ──
        repository.save(new KnowledgePoint("network",
                "IP 协议", "互联网协议（Internet Protocol），负责将数据包从源地址路由到目的地址。IPv4 使用 32 位地址，IPv6 使用 128 位地址。IP 协议提供无连接的尽力而为（best-effort）交付服务。", "协议"));
        repository.save(new KnowledgePoint("network",
                "ICMP 协议", "互联网控制消息协议（Internet Control Message Protocol），用于网络设备和主机之间传递控制消息和错误报告。最常见的应用是 ping 命令（使用 ICMP Echo Request/Reply）和 traceroute。", "协议"));
        repository.save(new KnowledgePoint("network",
                "路由选择算法", "路由协议分为内部网关协议（IGP）和外部网关协议（EGP）。常见 IGP 包括 RIP（距离向量）、OSPF（链路状态），EGP 主要是 BGP（路径向量）。路由器通过这些协议交换路由信息，构建路由表。", "概念"));
        repository.save(new KnowledgePoint("network",
                "子网划分与 CIDR", "子网掩码用于将 IP 地址划分为网络部分和主机部分。CIDR（无类别域间路由）使用斜线记法（如 /24）表示子网掩码长度，提高了 IP 地址分配效率并减少了路由表条目。", "概念"));

        // ── 数据链路层 (datalink) ──
        repository.save(new KnowledgePoint("datalink",
                "MAC 地址", "媒体访问控制地址（Media Access Control Address），是一个 48 位的硬件地址，通常表示为 12 个十六进制数字（如 00:1A:2B:3C:4D:5E）。前 24 位为 OUI（组织唯一标识符），后 24 位由制造商分配。", "概念"));
        repository.save(new KnowledgePoint("datalink",
                "ARP 协议", "地址解析协议（Address Resolution Protocol），用于将网络层的 IP 地址解析为数据链路层的 MAC 地址。主机通过广播 ARP 请求询问目标 IP 的 MAC 地址，目标主机单播 ARP 应答回应。", "协议"));
        repository.save(new KnowledgePoint("datalink",
                "以太网帧结构", "以太网帧包含目的 MAC 地址（6 字节）、源 MAC 地址（6 字节）、类型/长度字段（2 字节）、数据载荷（46~1500 字节）和 CRC 校验（4 字节）。前导码和帧起始定界符在物理层添加和移除。", "概念"));
        repository.save(new KnowledgePoint("datalink",
                "交换机工作原理", "交换机通过学习源 MAC 地址构建交换表（MAC 地址表），根据目的 MAC 地址进行精确转发。当目的 MAC 未知时泛洪到所有端口，收到应答后学习并记录对应端口，后续帧直接单播转发。", "设备"));

        // ── 物理层 (physical) ──
        repository.save(new KnowledgePoint("physical",
                "双绞线", "由多对绝缘铜线按一定密度螺旋扭绞而成的传输介质。常见分类有 UTP（非屏蔽双绞线）和 STP（屏蔽双绞线）。Cat5e 支持千兆以太网，Cat6/6a 支持万兆以太网。", "介质"));
        repository.save(new KnowledgePoint("physical",
                "光纤", "利用全内反射原理通过光信号传输数据的介质。分为单模光纤（SMF，芯径 8~10μm，适合长距离）和多模光纤（MMF，芯径 50~62.5μm，适合短距离）。具有高带宽、低衰减、抗电磁干扰等优点。", "介质"));
        repository.save(new KnowledgePoint("physical",
                "RJ-45 接口", "标准以太网物理接口，使用 8P8C（8 位置 8 触点）模块化连接器。10BASE-T 和 100BASE-TX 使用 2 对线（1-2、3-6），1000BASE-T 使用全部 4 对线。", "接口"));
        repository.save(new KnowledgePoint("physical",
                "编码与调制", "物理层将数字信号（0 和 1）转换为适合在传输介质上传播的形式。常见编码方案包括曼彻斯特编码、4B/5B 编码、PAM-5 等。调制技术包括调幅（ASK）、调频（FSK）和调相（PSK）。", "概念"));
    }
}
