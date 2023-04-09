# namespaces
resource "kubernetes_namespace" "ns1" {
  metadata {
    annotations = {
      name = "nimbus-services"
    }

    labels = {
      project = "nimbus-services"
    }

    name = "bookstore"
  }

  depends_on = [
    google_container_node_pool.primary_preemptible_nodes
  ]
}