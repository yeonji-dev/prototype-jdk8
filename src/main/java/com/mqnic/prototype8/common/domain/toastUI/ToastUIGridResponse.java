package com.mqnic.prototype8.common.domain.toastUI;

import java.util.List;

public class ToastUIGridResponse<T> {
    private boolean result;
    private Data<T> data;

    public ToastUIGridResponse() {}

    public ToastUIGridResponse(boolean result, Data<T> data) {
        this.result = result;
        this.data = data;
    }

    public boolean isResult() { return result; }
    public void setResult(boolean result) { this.result = result; }

    public Data<T> getData() { return data; }
    public void setData(Data<T> data) { this.data = data; }

    public static class Data<T> {
        private List<T> contents;
        private Pagination pagination;

        public Data() {}

        public Data(List<T> contents, Pagination pagination) {
            this.contents = contents;
            this.pagination = pagination;
        }

        public List<T> getContents() { return contents; }
        public void setContents(List<T> contents) { this.contents = contents; }

        public Pagination getPagination() { return pagination; }
        public void setPagination(Pagination pagination) { this.pagination = pagination; }
    }

    public static class Pagination {
        private int page;
        private long totalCount;
        private int perPage;

        public Pagination() {}

        public Pagination(int page, long totalCount, int perPage) {
            this.page = page;
            this.totalCount = totalCount;
            this.perPage = perPage;
        }

        public int getPage() { return page; }
        public void setPage(int page) { this.page = page; }

        public long getTotalCount() { return totalCount; }
        public void setTotalCount(long totalCount) { this.totalCount = totalCount; }

        public int getPerPage() { return perPage; }
        public void setPerPage(int perPage) { this.perPage = perPage; }
    }
}
