package com.frameforge.test.data.repository

import com.frameforge.test.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FrameForgeTestFRFGServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Threat Intelligence & Response",
            description = "Proactive threat hunting, real-time monitoring and rapid incident response for enterprise environments. We deploy SIEM solutions, analyse attack patterns and build a 24/7 defensive posture aligned with NIST and CIS frameworks.",
            price = 420.0,
            category = "Cybersecurity",
            durationMinutes = 100,
            features = listOf(
                "SIEM deployment and tuning",
                "Threat hunting and red team simulation",
                "Zero-day vulnerability management",
                "Incident containment and forensics",
                "Post-incident reporting and hardening",
            ),
            imageUrl = "https://images.unsplash.com/photo-1550751827-4bd374c3f58b?w=800",
        ),
        ServiceModel(
            id = 2,
            name = "Cloud Infrastructure Design",
            description = "End-to-end cloud architecture planning and implementation across AWS, Azure and GCP. We design high-availability, cost-efficient environments with built-in security controls, auto-scaling, and disaster recovery that align with your growth roadmap.",
            price = 560.0,
            category = "Cloud Engineering",
            durationMinutes = 130,
            features = listOf(
                "Infrastructure-as-Code with Terraform/CDK",
                "Multi-region failover architecture",
                "FinOps cost governance framework",
                "Container orchestration with Kubernetes",
                "Network segmentation and zero-trust design",
            ),
            imageUrl = "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800",
        ),
        ServiceModel(
            id = 3,
            name = "Workflow Automation & RPA",
            description = "Identify, design and deploy robotic process automation solutions that eliminate repetitive manual tasks. We map your operational bottlenecks, build automation pipelines using UiPath and Power Automate, and deliver measurable efficiency gains.",
            price = 390.0,
            category = "Process Automation",
            durationMinutes = 90,
            features = listOf(
                "Business process discovery and mapping",
                "ROI modelling and feasibility analysis",
                "UiPath / Power Automate bot development",
                "Exception handling and monitoring dashboards",
                "Staff enablement and handover training",
            ),
            imageUrl = "https://images.unsplash.com/photo-1518770660439-4636190af475?w=800",
        ),
        ServiceModel(
            id = 4,
            name = "Digital Strategy Roadmap",
            description = "A structured programme to define your three-year digital trajectory. We combine stakeholder workshops, market benchmarking and technology assessments to produce a prioritised transformation roadmap with clear ownership and success metrics.",
            price = 640.0,
            category = "Strategy & Advisory",
            durationMinutes = 160,
            features = listOf(
                "Digital maturity baseline assessment",
                "Stakeholder alignment workshops",
                "Competitive technology benchmarking",
                "Transformation initiative prioritisation",
                "OKR framework and governance model",
            ),
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=800",
        ),
        ServiceModel(
            id = 5,
            name = "Data Platform Engineering",
            description = "Modern data platform design from ingestion to analytics. We architect lakehouse environments, implement real-time streaming pipelines and build governed data products that enable self-service analytics and AI-ready datasets.",
            price = 510.0,
            category = "Data & Analytics",
            durationMinutes = 120,
            features = listOf(
                "Data lakehouse architecture and build",
                "Real-time streaming with Kafka and Spark",
                "Data catalogue and lineage governance",
                "BI layer with Power BI or Looker",
                "ML feature store design",
            ),
            imageUrl = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> = flowOf(services)
    fun observeById(id: Int): Flow<ServiceModel?> = flowOf(services.firstOrNull { it.id == id })
    fun getById(id: Int): ServiceModel? = services.firstOrNull { it.id == id }
}
